package util;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import http.enums.ServiceError;
import http.model.error.ErrorResponse;
import io.qameta.allure.Step;
import org.everit.json.schema.Schema;
import org.everit.json.schema.loader.SchemaLoader;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.junit.jupiter.api.Assertions;

import java.lang.reflect.Method;

/**
 * Утилитный класс для валидации.
 */
public class ResponseValidator {

    /**
     * Проверяет HTTP-код.
     *
     * @param expectedHttpCode ожидаемый HTTP-код
     * @param response ответ от сервиса
     */
    @Step("Валидация HTTP кода ответа")
    public static void  validateHttpCode(int expectedHttpCode, Object response) {
        int actualHttpCode = Assertions.assertDoesNotThrow(
                () -> (int) response.getClass().getMethod("getHttpCode").invoke(response),
                "Не удалось получить HTTP-код"
        );
        Assertions.assertEquals(expectedHttpCode, actualHttpCode,
                () -> String.format("Неверный HTTP-код: ожидался %d, получен %d",
                        expectedHttpCode, actualHttpCode)
        );
    }

    /**
     * Проверяет, что полученный HTTP-код и код ошибки соответствуют ожидаемому значению.
     *
     * @param error ожидаемая ошибка
     * @param response ответ от сервиса
     */
    @Step("Валидация кода ответа")
    public static void validateErrorResponse(ServiceError error, ErrorResponse response) {
        Assertions.assertNotNull(response, "Ошибка: получен null вместо ErrorResponse");

        Assertions.assertEquals(error.getCode(), response.getResponseCode(), () -> String.format(
                "Неверный код ошибки (responseCode): ожидался %d, получен %d",
                error.getCode(),
                response.getResponseCode()
        ));

        Assertions.assertEquals(error.getHttpCode(), response.getHttpCode(), () -> String.format(
                "Неверный HTTP-код (httpCode): ожидался %d, получен %d",
                error.getHttpCode(),
                response.getHttpCode()
        ));
    }

    /**
     * Проверяет, что JSON-ответ соответствует ожидаемой схеме.
     */
    @Step("Валидация JSON схемы")
    public static void validateJsonSchema(JsonNode schemaNode, Object responseObject) {
        try {
            ObjectMapper localObjectMapper = new ObjectMapper()
                    .registerModule(new JavaTimeModule())
                    .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false)
                    .setSerializationInclusion(JsonInclude.Include.NON_NULL);

            JSONObject jsonObject = new JSONObject(localObjectMapper.writeValueAsString(responseObject));
            Schema schema = SchemaLoader.load(new JSONObject(new JSONTokener(schemaNode.toString())));
            schema.validate(jsonObject);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка валидации JSON-схемы: " + e.getMessage(), e);
        }
    }

    /**
     * Проверяет ответ с пустым телом.
     */
    @Step("Валидация тела ответа")
    public static void validateEmptyResponse(Object response) {
        try {
            Method method = response.getClass().getMethod("isHasBody");
            boolean hasBody = (boolean) method.invoke(response);
            Assertions.assertFalse(hasBody, "Ожидался пустой ответ, но тело присутствует");
        } catch (Exception e) {
            Assertions.fail("Невозможно проверить, есть ли тело в ответе", e);
        }
    }
}