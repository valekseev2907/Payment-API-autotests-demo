package http.client;

import okhttp3.OkHttpClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.ConfigLoader;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/**
 * Фабрика для создания HTTP-клиентов.
 */
public class HttpClientFactory {
    private static final Logger logger = LoggerFactory.getLogger(HttpClientFactory.class);

    // Константы для конфигурации
    private static final String CONFIG_FILE_PATH = "application.properties";

    // Таймауты по умолчанию
    private static final int CONNECT_TIMEOUT = 10;
    private static final int READ_TIMEOUT = 10;
    private static final int WRITE_TIMEOUT = 10;

    /**
     * Создает HTTP-клиент с настройками по умолчанию.
     */
    public static CustomHttpClient createHttpClient() {
        // Создаем загрузчик конфигурации
        ConfigLoader configLoader = new ConfigLoader(CONFIG_FILE_PATH);

        // Создаем базовый OkHttp клиент
        OkHttpClient baseClient = new OkHttpClient.Builder()
                .connectTimeout(CONNECT_TIMEOUT, TimeUnit.SECONDS)
                .readTimeout(READ_TIMEOUT, TimeUnit.SECONDS)
                .writeTimeout(WRITE_TIMEOUT, TimeUnit.SECONDS)
                .build();

        // Создаем HTTP-клиент
        CustomHttpClient httpClient = new CustomHttpClient(configLoader, baseClient);

        String tokenUrl = configLoader.getProperty("auth.token.url");
        String clientId = configLoader.getProperty("auth.client.id");
        String clientSecret = configLoader.getProperty("auth.client.secret");

        // Авторизация опциональна: локальный демонстрационный сервис может работать без OAuth2.
        if (isConfigured(tokenUrl, clientId, clientSecret)) {
            try {
                String token = AuthTokenProvider.getToken(tokenUrl, clientId, clientSecret);
                httpClient.addHeader("Authorization", "Bearer " + token);
            } catch (IOException e) {
                logger.error("Не удалось получить токен авторизации: {}", e.getMessage());
            }
        }

        return httpClient;
    }

    private static boolean isConfigured(String... values) {
        for (String value : values) {
            if (value == null || value.isBlank()) {
                return false;
            }
        }
        return true;
    }
}
