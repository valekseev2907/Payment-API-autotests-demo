package spec.pin;

import config.BaseTest;
import config.provider.PinChangeRequestArgumentsProvider;
import http.builder.PinChangeRequestBuilder;
import http.model.error.ErrorResponse;
import http.model.pin.PinChangeRequest;
import http.model.pin.PinChangeResponse;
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

public class PinChangeSpecTests extends BaseTest {

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pan'. Позитивные сценарии")
    @ArgumentsSource(PinChangeRequestArgumentsProvider.PanPositiveProvider.class)
    void testValidPan(String pan) {
        PinChangeRequest request = PinChangeRequestBuilder.create();
        request.setPan(pan);
        PinChangeResponse response = httpManager.changePin(request);

        ResponseValidator.validateHttpCode(HTTP_OK, response);
        ResponseValidator.validateEmptyResponse(response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pan'. Негативные сценарии")
    @ArgumentsSource(PinChangeRequestArgumentsProvider.PanNegativeProvider.class)
    void testInvalidPan(String pan) {
        PinChangeRequest request = PinChangeRequestBuilder.create();
        request.setPan(pan);
        ErrorResponse response = httpManager.changePinError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @Test
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pinBlock' (Base64)")
    void testValidPinBlock() {
        PinChangeRequest request = PinChangeRequestBuilder.create();
        PinChangeResponse response = httpManager.changePin(request);

        ResponseValidator.validateHttpCode(HTTP_OK, response);
        ResponseValidator.validateEmptyResponse(response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'pinBlock'. Негативные сценарии")
    @ArgumentsSource(PinChangeRequestArgumentsProvider.PinBlockNegativeProvider.class)
    void testInvalidPinBlock(String pinBlock) {
        PinChangeRequest request = PinChangeRequestBuilder.create();
        request.setPinBlock(pinBlock);
        ErrorResponse response = httpManager.changePinError(request);

        ResponseValidator.validateErrorResponse(ERR_PIN_DECRYPT, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @Test
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("В запросе отсутствует поле 'pinBlock'")
    void testNullPinBlock() {
        PinChangeRequest request = PinChangeRequestBuilder.create();
        request.setPinBlock(null);
        ErrorResponse response = httpManager.changePinError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }
}