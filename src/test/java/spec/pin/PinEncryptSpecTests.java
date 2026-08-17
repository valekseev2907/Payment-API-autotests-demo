package spec.pin;

import config.BaseTest;
import config.provider.PinEncryptRequestArgumentsProvider;
import http.builder.PinEncryptRequestBuilder;
import http.model.error.ErrorResponse;
import http.model.pin.PinEncryptRequest;
import http.model.pin.PinEncryptResponse;
import io.qameta.allure.Severity;
import io.qameta.allure.Story;
import jdk.jfr.Description;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.ValueSource;
import util.ResponseValidator;

import static http.enums.ServiceError.ERR_BAD_REQUEST;
import static http.enums.ServiceError.ERR_INTERNAL_SERVER_ERROR;
import static io.qameta.allure.SeverityLevel.CRITICAL;
import static java.net.HttpURLConnection.HTTP_BAD_REQUEST;
import static java.net.HttpURLConnection.HTTP_OK;

public class PinEncryptSpecTests extends BaseTest {

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pan'. Позитивные сценарии")
    @ArgumentsSource(PinEncryptRequestArgumentsProvider.PanPositiveProvider.class)
    void testValidPan(String pan) {
        PinEncryptRequest request = PinEncryptRequestBuilder.create();
        request.setPan(pan);
        PinEncryptResponse response = httpManager.encryptPin(request);

        ResponseValidator.validateHttpCode(HTTP_OK, response);
        ResponseValidator.validateJsonSchema(PIN_ENCRYPT_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pan'. Негативные сценарии")
    @ArgumentsSource(PinEncryptRequestArgumentsProvider.PanNegativeProvider.class)
    void testInvalidPan(String pan) {
        PinEncryptRequest request = PinEncryptRequestBuilder.create();
        request.setPan(pan);
        ErrorResponse response = httpManager.encryptPinError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pin'. Позитивные сценарии")
    @ArgumentsSource(PinEncryptRequestArgumentsProvider.PinPositiveProvider.class)
    void testValidPin(String pin) {
        PinEncryptRequest request = PinEncryptRequestBuilder.create();
        request.setPin(pin);
        PinEncryptResponse response = httpManager.encryptPin(request);

        ResponseValidator.validateHttpCode(HTTP_OK, response);
        ResponseValidator.validateJsonSchema(PIN_ENCRYPT_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pin'. Негативные сценарии")
    @ArgumentsSource(PinEncryptRequestArgumentsProvider.PinNegativeProvider.class)
    void testInvalidPin(String pin) {
        PinEncryptRequest request = PinEncryptRequestBuilder.create();
        request.setPin(pin);
        ErrorResponse response = httpManager.encryptPinError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }
}