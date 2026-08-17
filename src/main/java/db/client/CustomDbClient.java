package db.client;

import db.entity.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.cfg.Configuration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.ConfigLoader;

import java.util.Properties;

/**
 * Клиент для работы с базой данных через Hibernate ORM.
 */
public class CustomDbClient {
    private static final Logger logger = LoggerFactory.getLogger(CustomDbClient.class);

    private static EntityManagerFactory entityManagerFactory;
    private static boolean initializationAttempted = false;
    private final String configFilePath;

    /**
     * Создает клиент базы данных с указанным файлом конфигурации.
     */
    public CustomDbClient(String configFilePath) {
        this.configFilePath = configFilePath;

        synchronized (CustomDbClient.class) {
            if (entityManagerFactory == null && !initializationAttempted) {
                initializeEntityManagerFactory();
            }
        }
    }

    /**
     * Инициализирует фабрику EntityManager.
     */
    private void initializeEntityManagerFactory() {
        initializationAttempted = true;
        Properties props = loadHibernateProperties();

        try {
            Configuration configuration = new Configuration();
            configuration.setProperties(props);

            // Регистрируем классы сущностей
            registerEntities(configuration);

            entityManagerFactory = configuration.buildSessionFactory();
        } catch (Exception e) {
            logger.error("Ошибка при инициализации EntityManagerFactory", e);
            throw new RuntimeException("Не удалось инициализировать EntityManagerFactory", e);
        }
    }

    /**
     * Регистрирует классы сущностей в конфигурации Hibernate.
     */
    private void registerEntities(Configuration configuration) {
        // Регистрируем все Entity-классы
        configuration.addAnnotatedClass(CiIssMasterKeyEntity.class);
        configuration.addAnnotatedClass(CiCardIssuedEntity.class);
        configuration.addAnnotatedClass(CardPinLmkEntity.class);
        configuration.addAnnotatedClass(AcquirerZpkKeyEntity.class);
        configuration.addAnnotatedClass(IssuerBdkKeyEntity.class);
        configuration.addAnnotatedClass(IssuerZpkKeyEntity.class);
    }

    /**
     * Загружает свойства Hibernate из конфигурации с поддержкой p6spy для логирования SQL.
     */
    private Properties loadHibernateProperties() {
        ConfigLoader configLoader = new ConfigLoader(configFilePath);
        Properties props = new Properties();

        // Выключаем стандартный вывод Hibernate
        props.put("hibernate.show_sql", "false");
        props.put("hibernate.format_sql", "false");

        // Устанавливаем диалект и стратегию схемы
        props.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
        props.put("hibernate.hbm2ddl.auto", "validate");

        // Настройки соединения с базой данных
        String url = configLoader.getProperty("db.jdbc.url");
        if (url != null) {
            // Модифицируем URL для использования перехватчика логов
            if (!url.startsWith("jdbc:p6spy:")) {
                url = "jdbc:p6spy:" + url.substring(5);
            }
            props.put("hibernate.connection.url", url);
        }

        // Настройки аутентификации и драйвера
        configLoader.copyToProperties(props, "db.jdbc.username", "hibernate.connection.username");
        configLoader.copyToProperties(props, "db.jdbc.password", "hibernate.connection.password");
        props.put("hibernate.connection.driver_class", "com.p6spy.engine.spy.P6SpyDriver");

        // Копируем настройки пула соединений
        configLoader.copyToProperties(props, "db.pool.connection-timeout", "hibernate.hikari.connectionTimeout");
        configLoader.copyToProperties(props, "db.pool.min-idle", "hibernate.hikari.minimumIdle");
        configLoader.copyToProperties(props, "db.pool.max-size", "hibernate.hikari.maximumPoolSize");
        configLoader.copyToProperties(props, "db.pool.idle-timeout", "hibernate.hikari.idleTimeout");

        return props;
    }

    /**
     * Создает новый EntityManager для работы с базой данных.
     */
    public EntityManager createEntityManager() {
        if (entityManagerFactory == null) {
            if (initializationAttempted) {
                throw new IllegalStateException("EntityManagerFactory не удалось инициализировать. Проверьте настройки соединения с базой данных.");
            } else {
                synchronized (CustomDbClient.class) {
                    if (entityManagerFactory == null && !initializationAttempted) {
                        initializeEntityManagerFactory();
                    }
                }

                if (entityManagerFactory == null) {
                    throw new IllegalStateException("EntityManagerFactory не удалось инициализировать после повторной попытки.");
                }
            }
        }

        try {
            return entityManagerFactory.createEntityManager();
        } catch (Exception e) {
            logger.error("Ошибка при создании EntityManager: {}", e.getMessage(), e);
            throw new RuntimeException("Не удалось создать EntityManager. Проверьте соединение и настройки.", e);
        }
    }

    /**
     * Закрывает клиент базы данных и освобождает ресурсы.
     */
    public void close() {
        synchronized (CustomDbClient.class) {
            if (entityManagerFactory != null && entityManagerFactory.isOpen()) {
                entityManagerFactory.close();
                entityManagerFactory = null;
                initializationAttempted = false;
            }
        }
    }
}