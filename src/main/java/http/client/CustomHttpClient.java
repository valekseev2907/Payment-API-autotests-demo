package http.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import http.model.error.ErrorResponse;
import io.qameta.allure.Attachment;
import lombok.Getter;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import util.BaseUtils;
import util.ConfigLoader;

import java.io.IOException;

/**
 * HTTP-клиент для работы с REST API.
 */
public class CustomHttpClient {

    private static final Logger logger = LoggerFactory.getLogger(CustomHttpClient.class);
    private static final MediaType JSON_MEDIA_TYPE = MediaType.get("application/json; charset=utf-8");

    private final OkHttpClient client;
    private final ConfigLoader config;
    private final ObjectMapper objectMapper;
    private final HeaderInterceptor headerInterceptor;
    private final ResponseHandler responseHandler;

    private String httpMethod = "POST";

    @Getter
    private int httpStatusCode;

    /**
     * Конструктор HTTP-клиента.
     */
    public CustomHttpClient(ConfigLoader config, OkHttpClient baseClient) {
        this.config = config;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        this.objectMapper.registerModule(new JavaTimeModule());
        this.headerInterceptor = new HeaderInterceptor();
        this.headerInterceptor.addHeader("Content-Type", "application/json");

        // Создаем клиент с перехватчиком заголовков
        this.client = baseClient.newBuilder()
                .addNetworkInterceptor(headerInterceptor)
                .build();

        // Создаем обработчик ответов
        this.responseHandler = new ResponseHandler(objectMapper);
    }

    /**
     * Сериализует объект запроса в JSON-строку.
     */
    private String serializeRequest(Object requestPayload) throws IOException {
        String requestBody = objectMapper.writeValueAsString(requestPayload);
        return objectMapper.writeValueAsString(objectMapper.readValue(requestBody, Object.class));
    }

    /**
     * Устанавливает HTTP-метод для запросов.
     */
    public void setHttpMethod(String method) {
        this.httpMethod = method.toUpperCase();
    }

    /**
     * Удаляет HTTP-заголовок из запроса.
     */
    public void removeHeader(String headerName) {
        this.headerInterceptor.removeHeader(headerName);
    }

    /**
     * Добавляет пользовательский HTTP-заголовок.
     */
    public void addHeader(String headerName, String headerValue) {
        this.headerInterceptor.addHeader(headerName, headerValue);
    }

    /**
     * Сбрасывает настройки клиента.
     */
    public void reset() {
        this.httpMethod = "POST";
        this.headerInterceptor.reset();
        this.headerInterceptor.addHeader("Content-Type", "application/json");
    }

    /**
     * Отправляет запрос и возвращает успешный ответ.
     *
     * @param requestPayload объект запроса
     * @param responseClass класс успешного ответа
     */
    public <REQ, RESP> RESP send(REQ requestPayload, Class<RESP> responseClass) {
        try {
            Response response = sendHttpRequest(requestPayload);
            String responseBody = response.body() != null ? response.body().string() : "";

            httpStatusCode = response.code();
            logger.info("Тело ответа:\n{}", BaseUtils.prettyPrintJson(responseBody, objectMapper));
            attachResponse(BaseUtils.prettyPrintJson(responseBody, objectMapper));

            response.close();

            if (httpStatusCode >= 200 && httpStatusCode < 300) {
                return responseHandler.deserializeResponse(responseBody, responseClass, httpStatusCode);
            }

            return null;
        } catch (Exception e) {
            logRequestError(e);
            return null;
        }
    }

    /**
     * Отправляет запрос и возвращает ошибку.
     *
     * @param requestPayload объект запроса
     */
    public <REQ> ErrorResponse send(REQ requestPayload) {
        try {
            Response response = sendHttpRequest(requestPayload);
            String responseBody = response.body() != null ? response.body().string() : "";

            httpStatusCode = response.code();
            logger.info("Тело ответа:\n{}", BaseUtils.prettyPrintJson(responseBody, objectMapper));
            attachResponse(BaseUtils.prettyPrintJson(responseBody, objectMapper));

            response.close();

            if (httpStatusCode >= 400) {
                return responseHandler.deserializeErrorResponse(responseBody, httpStatusCode);
            }

            return null;
        } catch (Exception e) {
            logRequestError(e);
            ErrorResponse error = new ErrorResponse();
            error.setResponseCode(-1);
            error.setResponseMessage("Внутренняя ошибка: " + e.getMessage());
            error.setHttpCode(0);
            return error;
        }
    }

    /**
     * Логирует ошибку HTTP-запроса.
     */
    private void logRequestError(Exception e) {
        logger.error("Ошибка при выполнении HTTP-запроса: {}", e.getMessage());
    }

    /**
     * Отправляет HTTP-запрос и возвращает ответ.
     */
    private <REQ> Response sendHttpRequest(REQ requestPayload) throws IOException {
        String endpoint = config.getEndpointForRequest(requestPayload);
        String url = config.getBaseUrl() + endpoint;

        String requestBody = serializeRequest(requestPayload);
        logger.info("Отправка {} запроса на URL: {}", httpMethod, url);
        logger.info("Тело запроса:\n{}", BaseUtils.prettyPrintJson(requestBody, objectMapper));
        attachRequest(BaseUtils.prettyPrintJson(requestBody, objectMapper));

        Request request = buildRequest(url, requestBody);
        Response response = client.newCall(request).execute();

        httpStatusCode = response.code();
        logger.info("Код ответа: {}", httpStatusCode);

        if (httpStatusCode == 401) {
            response.close();

            String newToken = AuthTokenProvider.getToken(
                    config.getProperty("auth.token.url"),
                    config.getProperty("auth.client.id"),
                    config.getProperty("auth.client.secret")
            );

            Request newRequest = request.newBuilder()
                    .header("Authorization", "Bearer " + newToken)
                    .build();

            response = client.newCall(newRequest).execute();
            httpStatusCode = response.code();
            logger.info("Код ответа после обновления токена: {}", httpStatusCode);
        }

        return response;
    }

    /**
     * Создает объект запроса.
     */
    private Request buildRequest(String url, String requestBody) {
        Request.Builder builder = new Request.Builder().url(url);

        // Для GET запросов не используем тело
        if (httpMethod.equals("GET")) {
            return builder.get().build();
        }

        // Для DELETE без тела используем метод delete()
        if (httpMethod.equals("DELETE") && requestBody.equals("{}")) {
            return builder.delete().build();
        }

        // Для всех остальных методов используем тело
        RequestBody body = RequestBody.create(requestBody, JSON_MEDIA_TYPE);
        return builder.method(httpMethod, body).build();
    }

    // Логирование в отчете Allure
    @Attachment(value = "HTTP-запрос", type = "application/json", fileExtension = "json")
    private String attachRequest(String requestBody) {
        return requestBody;
    }

    @Attachment(value = "HTTP-ответ", type = "application/json", fileExtension = "json")
    private String attachResponse(String responseBody) {
        return responseBody;
    }
}