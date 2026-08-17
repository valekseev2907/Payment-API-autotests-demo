package spec.pin;

import config.BaseTest;
import config.provider.PinTranslateRequestArgumentsProvider;
import http.builder.PinTranslateRequestBuilder;
import http.model.error.ErrorResponse;
import http.model.pin.PinTranslateRequest;
import http.model.pin.PinTranslateResponse;
import io.qameta.allure.Severity;
import io.qameta.allure.Story;
import jdk.jfr.Description;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.ValueSource;
import util.ResponseValidator;

import static http.enums.ServiceError.*;
import static io.qameta.allure.SeverityLevel.CRITICAL;
import static java.net.HttpURLConnection.HTTP_BAD_REQUEST;
import static java.net.HttpURLConnection.HTTP_OK;

public class PinTranslateSpecTests extends BaseTest {

    @Test
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка схемы успешного ответа на запрос трансляции PIN")
    void testPinTranslateResponseSchema() {
        PinTranslateRequest request = PinTranslateRequestBuilder.create();
        PinTranslateResponse response = httpManager.translatePin(request);

        ResponseValidator.validateHttpCode(HTTP_OK, response);
        ResponseValidator.validateJsonSchema(PIN_TRANSLATE_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pan'. Позитивные сценарии")
    @ArgumentsSource(PinTranslateRequestArgumentsProvider.PanPositiveProvider.class)
    void testValidPan(String pan) {
        PinTranslateRequest request = PinTranslateRequestBuilder.create();
        request.setPan(pan);
        ErrorResponse response = httpManager.translatePinError(request);

        ResponseValidator.validateErrorResponse(ERR_PIN_TRANSLATE, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pan'. Негативные сценарии")
    @ArgumentsSource(PinTranslateRequestArgumentsProvider.PanNegativeProvider.class)
    void testInvalidPan(String pan) {
        PinTranslateRequest request = PinTranslateRequestBuilder.create();
        request.setPan(pan);
        ErrorResponse response = httpManager.translatePinError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'acquirerId'. Позитивные сценарии")
    @ArgumentsSource(PinTranslateRequestArgumentsProvider.AcquirerIdPositiveProvider.class)
    void testValidAcquirerId(Integer acquirerId) {
        PinTranslateRequest request = PinTranslateRequestBuilder.create();
        request.setAcquirerId(acquirerId);
        ErrorResponse response = httpManager.translatePinError(request);

        ResponseValidator.validateErrorResponse(ERR_ISSUER_BDK_KEY_NOT_FOUND, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'acquirerId'. Негативные сценарии")
    @ArgumentsSource(PinTranslateRequestArgumentsProvider.AcquirerIdNegativeProvider.class)
    void testInvalidAcquirerId(Integer acquirerId) {
        PinTranslateRequest request = PinTranslateRequestBuilder.create();
        request.setAcquirerId(acquirerId);
        ErrorResponse response = httpManager.translatePinError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'issuerId'. Позитивные сценарии")
    @ArgumentsSource(PinTranslateRequestArgumentsProvider.IssuerIdPositiveProvider.class)
    void testValidIssuerId(Integer issuerId) {
        PinTranslateRequest request = PinTranslateRequestBuilder.create();
        request.setIssuerId(issuerId);
        ErrorResponse response = httpManager.translatePinError(request);

        ResponseValidator.validateErrorResponse(ERR_ISSUER_ZPK_KEY_NOT_FOUND, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'issuerId'. Негативные сценарии")
    @ArgumentsSource(PinTranslateRequestArgumentsProvider.IssuerIdNegativeProvider.class)
    void testInvalidIssuerId(Integer issuerId) {
        PinTranslateRequest request = PinTranslateRequestBuilder.create();
        request.setIssuerId(issuerId);
        ErrorResponse response = httpManager.translatePinError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pinSecInfo'. Позитивные сценарии")
    @ArgumentsSource(PinTranslateRequestArgumentsProvider.PinSecInfoPositiveProvider.class)
    void testValidPinSecInfo(String pinSecInfo) {
        PinTranslateRequest request = PinTranslateRequestBuilder.create();
        request.setPinSecInfo(pinSecInfo);
        ErrorResponse response = httpManager.translatePinError(request);

        ResponseValidator.validateErrorResponse(ERR_PIN_TRANSLATE, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pinSecInfo'. Негативные сценарии")
    @ArgumentsSource(PinTranslateRequestArgumentsProvider.PinSecInfoNegativeProvider.class)
    void testInvalidPinSecInfo(String pinSecInfo) {
        PinTranslateRequest request = PinTranslateRequestBuilder.create();
        request.setPinSecInfo(pinSecInfo);
        ErrorResponse response = httpManager.translatePinError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @Test
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Параметр 'pinSecInfo' отсутствует в запросе")
    void testNullPinSecInfo() {
        PinTranslateRequest request = PinTranslateRequestBuilder.create();
        request.setPinSecInfo(null);
        ErrorResponse response = httpManager.translatePinError(request);

        ResponseValidator.validateErrorResponse(ERR_INTERNAL_SERVER_ERROR, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pinBlock'. Позитивные сценарии")
    @ArgumentsSource(PinTranslateRequestArgumentsProvider.PinBlockPositiveProvider.class)
    void testValidPinBlock(String pinBlock) {
        PinTranslateRequest request = PinTranslateRequestBuilder.create();
        request.setPinBlock(pinBlock);
        ErrorResponse response = httpManager.translatePinError(request);

        ResponseValidator.validateErrorResponse(ERR_PIN_TRANSLATE, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pinBlock'. Негативные сценарии")
    @ArgumentsSource(PinTranslateRequestArgumentsProvider.PinBlockNegativeProvider.class)
    void testInvalidPinBlock(String pinBlock) {
        PinTranslateRequest request = PinTranslateRequestBuilder.create();
        request.setPinBlock(pinBlock);
        ErrorResponse response = httpManager.translatePinError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }
}
