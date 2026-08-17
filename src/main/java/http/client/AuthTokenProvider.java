package http.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

/**
 * Провайдер JWT токенов для авторизации запросов.
 */
public class AuthTokenProvider {
    private static final Logger logger = LoggerFactory.getLogger(AuthTokenProvider.class);

    private static final OkHttpClient client = new OkHttpClient.Builder()
            .connectTimeout(5, TimeUnit.SECONDS)
            .readTimeout(5, TimeUnit.SECONDS)
            .build();

    private static final ObjectMapper objectMapper = new ObjectMapper();

    // Кэш токена
    private static String accessToken = null;
    private static Instant expirationTime = null;

    /**
     * Получает действительный JWT токен.
     * Если токен отсутствует или истек, запрашивает новый.
     *
     * @param tokenUrl URL для получения токена
     * @param clientId ID клиента
     * @param clientSecret секрет клиента
     * @return JWT токен для авторизации
     * @throws IOException при ошибке получения токена
     */
    public static String getToken(String tokenUrl, String clientId, String clientSecret) throws IOException {
        if (isTokenValid()) {
            return accessToken;
        }

        logger.info("Получение нового токена");

        // Формируем тело запроса
        RequestBody formBody = new FormBody.Builder()
                .add("grant_type", "client_credentials")
                .add("client_id", clientId)
                .add("client_secret", clientSecret)
                .build();

        // Создаем и отправляем запрос
        Request request = new Request.Builder()
                .url(tokenUrl)
                .post(formBody)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Ошибка получения токена: " + response.code());
            }

            assert response.body() != null;
            String responseBody = response.body().string();
            JsonNode node = objectMapper.readTree(responseBody);

            // Получаем токен и его время жизни
            accessToken = node.get("access_token").asText();
            int expiresIn = node.has("expires_in") ? node.get("expires_in").asInt() : 3600;

            // Устанавливаем срок действия (-10 секунд для подстраховки)
            expirationTime = Instant.now().plusSeconds(expiresIn - 10);

            logger.info("Получен новый токен, действует до {}", expirationTime);
            return accessToken;
        }
    }

    /**
     * Проверяет, действителен ли текущий токен.
     *
     * @return true, если токен действителен
     */
    private static boolean isTokenValid() {
        return accessToken != null &&
                expirationTime != null &&
                Instant.now().isBefore(expirationTime);
    }
}