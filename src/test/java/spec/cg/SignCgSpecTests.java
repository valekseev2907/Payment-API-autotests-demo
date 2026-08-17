package spec.cg;

import config.BaseTest;
import config.provider.SignCgRequestArgumentsProvider;
import http.builder.SignCgRequestBuilder;
import http.model.cg.SignCgRequest;
import http.model.cg.SignCgResponse;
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

public class SignCgSpecTests extends BaseTest {

    @Test
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка схемы успешного ответа на запрос подписи криптограммы")
    void testSignCgResponseSchema() {
        SignCgRequest request = SignCgRequestBuilder.create();
        SignCgResponse response = httpManager.signCryptogram(request);

        ResponseValidator.validateHttpCode(HTTP_OK, response);
        ResponseValidator.validateJsonSchema(SIGN_CG_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cryptogram'. Позитивные сценарии")
    @ArgumentsSource(SignCgRequestArgumentsProvider.CryptogramPositiveProvider.class)
    void testValidCryptogram(String cryptogram) {
        SignCgRequest request = SignCgRequestBuilder.create();
        request.setCryptogram(cryptogram);
        SignCgResponse response = httpManager.signCryptogram(request);

        ResponseValidator.validateHttpCode(HTTP_OK, response);
        ResponseValidator.validateJsonSchema(SIGN_CG_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cryptogram'. Негативные сценарии")
    @ArgumentsSource(SignCgRequestArgumentsProvider.CryptogramNegativeProvider.class)
    void testInvalidCryptogram(String cryptogram) {
        SignCgRequest request = SignCgRequestBuilder.create();
        request.setCryptogram(cryptogram);
        ErrorResponse response = httpManager.signCryptogramError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardNum'. Позитивные сценарии")
    @ArgumentsSource(SignCgRequestArgumentsProvider.CardNumPositiveProvider.class)
    void testValidCardNum(Long cardNum) {
        SignCgRequest request = SignCgRequestBuilder.create();
        request.setCardNum(cardNum);
        ErrorResponse response = httpManager.signCryptogramError(request);

        ResponseValidator.validateErrorResponse(ERR_ISSUER_KEYS_NOT_FOUND, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardNum'. Негативные сценарии")
    @ArgumentsSource(SignCgRequestArgumentsProvider.CardNumNegativeProvider.class)
    void testInvalidCardNum(Long cardNum) {
        SignCgRequest request = SignCgRequestBuilder.create();
        request.setCardNum(cardNum);
        ErrorResponse response = httpManager.signCryptogramError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardPsn'. Позитивные сценарии")
    @ArgumentsSource(SignCgRequestArgumentsProvider.CardPsnPositiveProvider.class)
    void testValidCardPsn(Integer cardPsn) {
        SignCgRequest request = SignCgRequestBuilder.create();
        request.setCardPsn(cardPsn);
        ErrorResponse response = httpManager.signCryptogramError(request);

        ResponseValidator.validateErrorResponse(ERR_ISSUER_KEYS_NOT_FOUND, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardPsn'. Негативные сценарии")
    @ArgumentsSource(SignCgRequestArgumentsProvider.CardPsnNegativeProvider.class)
    void testInvalidCardPsn(Integer cardPsn) {
        SignCgRequest request = SignCgRequestBuilder.create();
        request.setCardPsn(cardPsn);
        ErrorResponse response = httpManager.signCryptogramError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardTransactionNum'. Позитивные сценарии")
    @ArgumentsSource(SignCgRequestArgumentsProvider.CardTransactionNumPositiveProvider.class)
    void testValidCardTransactionNum(Integer cardTransactionNum) {
        SignCgRequest request = SignCgRequestBuilder.create();
        request.setCardTransactionNum(cardTransactionNum);
        SignCgResponse response = httpManager.signCryptogram(request);

        ResponseValidator.validateHttpCode(HTTP_OK, response);
        ResponseValidator.validateJsonSchema(SIGN_CG_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardTransactionNum'. Негативные сценарии")
    @ArgumentsSource(SignCgRequestArgumentsProvider.CardTransactionNumNegativeProvider.class)
    void testInvalidCardTransactionNum(Integer cardTransactionNum) {
        SignCgRequest request = SignCgRequestBuilder.create();
        request.setCardTransactionNum(cardTransactionNum);
        ErrorResponse response = httpManager.signCryptogramError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(POSITIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardChallenge'. Позитивные сценарии")
    @ArgumentsSource(SignCgRequestArgumentsProvider.CardChallengePositiveProvider.class)
    void testValidCardChallenge(String cardChallenge) {
        SignCgRequest request = SignCgRequestBuilder.create();
        request.setCardChallenge(cardChallenge);
        SignCgResponse response = httpManager.signCryptogram(request);

        ResponseValidator.validateHttpCode(HTTP_OK, response);
        ResponseValidator.validateJsonSchema(SIGN_CG_RESPONSE_SCHEMA, response);
    }

    @ParameterizedTest
    @Story(NEGATIVE)
    @Severity(CRITICAL)
    @Description("Проверка формата поля 'cardTransactionNum'. Негативные сценарии")
    @ArgumentsSource(SignCgRequestArgumentsProvider.CardChallengeNegativeProvider.class)
    void testInvalidCardChallenge(String cardTransactionNum) {
        SignCgRequest request = SignCgRequestBuilder.create();
        request.setCardChallenge(cardTransactionNum);
        ErrorResponse response = httpManager.signCryptogramError(request);

        ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
        ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
    }
}