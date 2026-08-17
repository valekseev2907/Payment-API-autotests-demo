package spec.arqc;

import config.BaseTest;
import config.provider.ArqcVerifyRequestArgumentsProvider;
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
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.ValueSource;
import util.ResponseValidator;

import static http.enums.ServiceError.*;
import static io.qameta.allure.SeverityLevel.CRITICAL;
import static java.net.HttpURLConnection.HTTP_BAD_REQUEST;
import static java.net.HttpURLConnection.HTTP_OK;

public class ArqcSpecTests extends BaseTest {

    @Test
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка схемы успешного ответа на запрос ARQC")
    void testArqcResponseSchema() {
        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        ArpcResponse response = httpManager.verifyArqc(request);

        ResponseValidator.validateHttpCode(HTTP_OK, response);
        ResponseValidator.validateJsonSchema(ARQC_VERIFY_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardNum'. Позитивные сценарии")
    @ArgumentsSource(ArqcVerifyRequestArgumentsProvider.CardNumPositiveProvider.class)
    void testValidCardNum(Long cardNum) {
        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        request.setCardNum(cardNum);
        ErrorResponse response = httpManager.verifyArqcError(request);

        ResponseValidator.validateErrorResponse(ERR_ISSUER_KEYS_NOT_FOUND, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardNum'. Негативные сценарии")
    @ArgumentsSource(ArqcVerifyRequestArgumentsProvider.CardNumNegativeProvider.class)
    void testInvalidCardNum(Long cardNum) {
        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        request.setCardNum(cardNum);
        ErrorResponse response = httpManager.verifyArqcError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardPsn'. Позитивные сценарии")
    @ArgumentsSource(ArqcVerifyRequestArgumentsProvider.CardPsnPositiveProvider.class)
    void testValidCardPsn(Integer cardPsn) {
        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        request.setCardPsn(cardPsn);
        ErrorResponse response = httpManager.verifyArqcError(request);

        ResponseValidator.validateErrorResponse(ERR_ISSUER_KEYS_NOT_FOUND, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardPsn'. Негативные сценарии")
    @ArgumentsSource(ArqcVerifyRequestArgumentsProvider.CardPsnNegativeProvider.class)
    void testInvalidCardPsn(Integer cardPsn) {
        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        request.setCardPsn(cardPsn);
        ErrorResponse response = httpManager.verifyArqcError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardTransactionNum'. Позитивные сценарии")
    @ArgumentsSource(ArqcVerifyRequestArgumentsProvider.CardTransactionNumPositiveProvider.class)
    void testValidCardTransactionNum(Short cardTransactionNum) {
        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        request.setCardTransactionNum(cardTransactionNum);
        ErrorResponse response = httpManager.verifyArqcError(request);

        ResponseValidator.validateErrorResponse(ERR_INCORRECT_ARQC, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardTransactionNum'. Негативные сценарии")
    @ArgumentsSource(ArqcVerifyRequestArgumentsProvider.CardTransactionNumNegativeProvider.class)
    void testInvalidCardTransactionNum(Short cardTransactionNum) {
        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        request.setCardTransactionNum(cardTransactionNum);
        ErrorResponse response = httpManager.verifyArqcError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'unpredictableNumber'. Позитивные сценарии")
    @ArgumentsSource(ArqcVerifyRequestArgumentsProvider.UnpredictableNumberPositiveProvider.class)
    void testValidUnpredictableNumber(Long unpredictableNumber) {
        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        request.setUnpredictableNumber(unpredictableNumber);
        ErrorResponse response = httpManager.verifyArqcError(request);

        ResponseValidator.validateErrorResponse(ERR_INCORRECT_ARQC, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'unpredictableNumber'. Негативные сценарии")
    @ArgumentsSource(ArqcVerifyRequestArgumentsProvider.UnpredictableNumberNegativeProvider.class)
    void testInvalidUnpredictableNumber(Long unpredictableNumber) {
        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        request.setUnpredictableNumber(unpredictableNumber);
        ErrorResponse response = httpManager.verifyArqcError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardRawData'. Позитивные сценарии")
    @ArgumentsSource(ArqcVerifyRequestArgumentsProvider.CardRawDataPositiveProvider.class)
    void testValidCardRawData(String cardRawData) {
        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        request.setCardRawData(cardRawData);
        ErrorResponse response = httpManager.verifyArqcError(request);

        ResponseValidator.validateErrorResponse(ERR_INCORRECT_ARQC, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardRawData'. Негативные сценарии")
    @ArgumentsSource(ArqcVerifyRequestArgumentsProvider.CardRawDataNegativeProvider.class)
    void testInvalidCardRawData(String cardRawData) {
        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        request.setCardRawData(cardRawData);
        ErrorResponse response = httpManager.verifyArqcError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardCertificate'. Позитивные сценарии")
    @ArgumentsSource(ArqcVerifyRequestArgumentsProvider.CardCertificatePositiveProvider.class)
    void testValidCardCertificate(String cardCertificate) {
        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        request.setCardCertificate(cardCertificate);
        ErrorResponse response = httpManager.verifyArqcError(request);

        ResponseValidator.validateErrorResponse(ERR_INCORRECT_ARQC, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardCertificate'. Негативные сценарии")
    @ArgumentsSource(ArqcVerifyRequestArgumentsProvider.CardCertificateNegativeProvider.class)
    void testInvalidCardCertificate(String cardCertificate) {
        ArqcVerifyRequest request = ArqcVerifyRequestBuilder.create();
        request.setCardCertificate(cardCertificate);
        ErrorResponse response = httpManager.verifyArqcError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }
}
