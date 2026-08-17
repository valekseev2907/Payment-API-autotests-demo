package http.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import http.model.error.ErrorResponse;

import java.lang.reflect.Method;

/**
 * Обработчик HTTP-ответов
 */
public class ResponseHandler {

    private final ObjectMapper objectMapper;

    public ResponseHandler(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    /**
     * Десериализует JSON-ответ в объект.
     */
    public <T> T deserializeResponse(String responseBody, Class<T> responseClass, int httpCode) throws Exception {
        T response;

        if (responseBody == null || responseBody.trim().isEmpty()) {
            response = responseClass.getDeclaredConstructor().newInstance();
            setHttpCode(response, httpCode);
            setHasBody(response, false);
            return response;
        }

        response = objectMapper.readValue(responseBody, responseClass);
        setHttpCode(response, httpCode);
        setHasBody(response, true);
        return response;
    }

    /**
     * Сохраняем тело ответа.
     */
    private <T> void setHasBody(T response, boolean hasBody) {
        try {
            Method setMethod = response.getClass().getMethod("setHasBody", boolean.class);
            setMethod.invoke(response, hasBody);
        } catch (Exception ignored) {
        }
    }

    /**
     * Десериализует JSON-ответ с ошибкой.
     */
    public ErrorResponse deserializeErrorResponse(String body, int httpCode) {
        ErrorResponse error = new ErrorResponse();
        error.setHttpCode(httpCode);

        if (body == null || body.trim().isEmpty()) {
            error.setResponseCode(-1);
            error.setResponseMessage("Пустой ответ с ошибкой");
            return error;
        }

        String trimmed = body.trim().toLowerCase();
        if (trimmed.startsWith("<!doctype html") || trimmed.startsWith("<html")) {
            // HTML-ответ вместо JSON
            error.setResponseCode(httpCode);
            error.setResponseMessage("Получен HTML-ответ от сервера");
            return error;
        }

        try {
            // Основная попытка: полная десериализация
            error = objectMapper.readValue(body, ErrorResponse.class);
            error.setHttpCode(httpCode);
            return error;
        } catch (Exception e) {
            try {
                // Фоллбэк: вручную читаем нужные поля
                JsonNode node = objectMapper.readTree(body);
                error.setResponseCode(node.path("responseCode").asInt(-2));
                error.setResponseMessage(node.path("responseMessage").asText("Ошибка сервера"));
            } catch (Exception ex) {
                error.setResponseCode(-2);
                error.setResponseMessage("Ошибка при разборе ответа: " + ex.getMessage());
            }
        }

        return error;
    }

    /**
     * Устанавливает HTTP код в объект ответа
     */
    private <T> void setHttpCode(T response, int httpCode) {
        if (response == null) {
            return;
        }

        try {
            Method setHttpCodeMethod = response.getClass().getMethod("setHttpCode", int.class);
            setHttpCodeMethod.invoke(response, httpCode);
        } catch (Exception e) {
            // Игнорируем, если метода нет
        }
    }
}