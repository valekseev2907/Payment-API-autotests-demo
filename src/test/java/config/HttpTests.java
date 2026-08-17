package config;

import http.builder.ArqcVerifyRequestBuilder;
import http.model.arqc.ArpcResponse;
import http.model.arqc.ArqcVerifyRequest;
import http.model.error.ErrorResponse;
import io.qameta.allure.Severity;
import io.qameta.allure.Story;
import jdk.jfr.Description;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import util.ResponseValidator;

import static http.enums.ServiceError.ERR_BAD_REQUEST;
import static http.enums.ServiceError.ERR_INTERNAL_SERVER_ERROR;
import static io.qameta.allure.SeverityLevel.CRITICAL;
import static java.net.HttpURLConnection.HTTP_BAD_REQUEST;
import static java.net.HttpURLConnection.HTTP_OK;

public class HttpTests extends BaseTest {

    @AfterEach
    void tearDown() {
        httpClient.reset();
    }

    @Test
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Отсутствует тело запроса")
    void nullRequestBody() {
        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.createEmptyRequest();
        ErrorResponse response = httpManager.verifyArqcError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @ValueSource(strings = {"PATCH", "PUT", "GET", "DELETE"})
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Метод запроса не поддерживается")
    void requestMethodIsNotSupported(String method) {
        httpClient.setHttpMethod(method);

        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        ErrorResponse response = httpManager.verifyArqcError(request);

        ResponseValidator.validateErrorResponse(ERR_INTERNAL_SERVER_ERROR, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest(name = "Запрос без заголовка {0}")
    @ValueSource(strings = {
            "Accept",
            "User-Agent",
            "Connection",
            "Accept-Encoding"
    })
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("В запросе отсутствуют необязательные HTTP-заголовки")
    void requestWithoutOptionalHeader(String headerName) {
        httpClient.removeHeader(headerName);

        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        ArpcResponse response = httpManager.verifyArqc(request);

        ResponseValidator.validateHttpCode(HTTP_OK, response);
        ResponseValidator.validateJsonSchema(ARQC_VERIFY_RESPONSE_SCHEMA, response);
    }

    @Test
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("В запросе отсутствует заголовок 'Content-Type'")
    void requestWithoutContentTypeHeader() {
        httpClient.removeHeader("Content-Type");

        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        ErrorResponse response = httpManager.verifyArqcError(request);

        ResponseValidator.validateErrorResponse(ERR_INTERNAL_SERVER_ERROR, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @Test
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("В запросе пользовательский заголовок")
    void requestWithCustomHeader() {
        httpClient.addHeader("X-Custom-Header", "TestValue");

        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        ArpcResponse response = httpManager.verifyArqc(request);

        ResponseValidator.validateHttpCode(HTTP_OK, response);
        ResponseValidator.validateJsonSchema(ARQC_VERIFY_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest(name = "Запрос без заголовка {0}")
    @ValueSource(strings = {
            "Content-Length",
            "Host"
    })
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("В запросе отсутствуют обязательные HTTP-заголовки")
    void requestWithoutMandatoryHeader(String headerName) {
        httpClient.removeHeader(headerName);

        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        ErrorResponse response = httpManager.verifyArqcError(request);

        ResponseValidator.validateHttpCode(HTTP_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }
}