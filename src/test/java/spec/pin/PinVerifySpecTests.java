package spec.pin;

import config.BaseTest;
import config.provider.PinVerifyRequestArgumentsProvider;
import http.builder.PinVerifyRequestBuilder;
import http.model.error.ErrorResponse;
import http.model.pin.PinVerifyRequest;
import http.model.pin.PinVerifyResponse;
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

public class PinVerifySpecTests extends BaseTest {

    @Test
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cryptType'. DUKPT")
    void testCryptTypeDukpt() {
        PinVerifyRequest request = PinVerifyRequestBuilder.create();
        PinVerifyResponse response = httpManager.verifyPin(request);

        ResponseValidator.validateHttpCode(HTTP_OK, response);
        ResponseValidator.validateEmptyResponse(response);
    }

    @Test
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cryptType'. ZPK")
    void testValidCryptTypeZpk() {
        PinVerifyRequest request = PinVerifyRequestBuilder.create();
        request.setCryptType("ZPK");
        ErrorResponse response = httpManager.verifyPinError(request);

        ResponseValidator.validateErrorResponse(ERR_PIN_IS_INCORRECT, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cryptType'. Негативные сценарии")
    @ArgumentsSource(PinVerifyRequestArgumentsProvider.CryptTypeNegativeProvider.class)
    void testInvalidCryptType(String cryptType) {
        PinVerifyRequest request = PinVerifyRequestBuilder.create();
        request.setCryptType(cryptType);
        ErrorResponse response = httpManager.verifyPinError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pan'. Позитивные сценарии")
    @ArgumentsSource(PinVerifyRequestArgumentsProvider.PanPositiveProvider.class)
    void testValidPan(String pan) {
        PinVerifyRequest request = PinVerifyRequestBuilder.create();
        request.setPan(pan);
        ErrorResponse response = httpManager.verifyPinError(request);

        ResponseValidator.validateErrorResponse(ERR_PIN_IS_INCORRECT, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pan'. Негативные сценарии")
    @ArgumentsSource(PinVerifyRequestArgumentsProvider.PanNegativeProvider.class)
    void testInvalidPan(String pan) {
        PinVerifyRequest request = PinVerifyRequestBuilder.create();
        request.setPan(pan);
        ErrorResponse response = httpManager.verifyPinError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'acquirerId'. Позитивные сценарии")
    @ArgumentsSource(PinVerifyRequestArgumentsProvider.AcquirerIdPositiveProvider.class)
    void testValidAcquirerId(Integer acquirerId) {
        PinVerifyRequest request = PinVerifyRequestBuilder.create();
        request.setAcquirerId(acquirerId);
        ErrorResponse response = httpManager.verifyPinError(request);

        ResponseValidator.validateErrorResponse(ERR_ISSUER_ZPK_KEY_NOT_FOUND, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'acquirerId'. Негативные сценарии")
    @ArgumentsSource(PinVerifyRequestArgumentsProvider.AcquirerIdNegativeProvider.class)
    void testInvalidAcquirerId(Integer acquirerId) {
        PinVerifyRequest request = PinVerifyRequestBuilder.create();
        request.setAcquirerId(acquirerId);
        ErrorResponse response = httpManager.verifyPinError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pinSecInfo'. Позитивные сценарии")
    @ArgumentsSource(PinVerifyRequestArgumentsProvider.PinSecInfoPositiveProvider.class)
    void testValidPinSecInfo(String pinSecInfo) {
        PinVerifyRequest request = PinVerifyRequestBuilder.create();
        request.setPinSecInfo(pinSecInfo);
        ErrorResponse response = httpManager.verifyPinError(request);

        ResponseValidator.validateErrorResponse(ERR_PIN_HSM_PROCESS, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pinSecInfo'. Негативные сценарии")
    @ArgumentsSource(PinVerifyRequestArgumentsProvider.PinSecInfoNegativeProvider.class)
    void testInvalidPinSecInfo(String pinSecInfo) {
        PinVerifyRequest request = PinVerifyRequestBuilder.create();
        request.setPinSecInfo(pinSecInfo);
        ErrorResponse response = httpManager.verifyPinError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pinBlock'. Позитивные сценарии")
    @ArgumentsSource(PinVerifyRequestArgumentsProvider.PinBlockPositiveProvider.class)
    void testValidPinBlock(String pinBlock) {
        PinVerifyRequest request = PinVerifyRequestBuilder.create();
        request.setPinBlock(pinBlock);
        ErrorResponse response = httpManager.verifyPinError(request);

        ResponseValidator.validateErrorResponse(ERR_PIN_IS_INCORRECT, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pinBlock'. Негативные сценарии")
    @ArgumentsSource(PinVerifyRequestArgumentsProvider.PinBlockNegativeProvider.class)
    void testInvalidPinBlock(String pinBlock) {
        PinVerifyRequest request = PinVerifyRequestBuilder.create();
        request.setPinBlock(pinBlock);
        ErrorResponse response = httpManager.verifyPinError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }
} 
