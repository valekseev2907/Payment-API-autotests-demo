package db.client;

/**
 * Фабрика для создания клиентов базы данных.
 */
public class DbClientFactory {

    private static final String CONFIG_FILE_PATH = "application.properties";

    /**
     * Создает клиент базы данных с настройками по умолчанию.
     *
     * @return клиент базы данных
     */
    public static CustomDbClient createDbClient() {
        return new CustomDbClient(CONFIG_FILE_PATH);
    }
}