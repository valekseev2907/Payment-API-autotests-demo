package util;

import http.client.CustomHttpClient;
import http.model.arqc.ArpcResponse;
import http.model.arqc.ArqcVerifyRequest;
import http.model.cg.SignCgRequest;
import http.model.cg.SignCgResponse;
import http.model.error.ErrorResponse;
import http.model.pin.*;
import io.qameta.allure.Step;

/**
 * Менеджер для работы с HTTP CLIENT.
 */
public class HttpManager {

    private final CustomHttpClient httpClient;

    public HttpManager(CustomHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    // === Методы для работы с криптограммами ===

    /**
     * Отправляет запрос на подпись криптограммы, ожидая успешный ответ.
     */
    @Step("Запрос на подпись криптограммы")
    public SignCgResponse signCryptogram(SignCgRequest request) {
        return httpClient.send(request, SignCgResponse.class);
    }

    /**
     * Отправляет запрос на подпись криптограммы, ожидая ошибку.
     */
    @Step("Запрос на подпись криптограммы")
    public ErrorResponse signCryptogramError(SignCgRequest request) {
        return httpClient.send(request);
    }

    // === Методы для работы с ARQC ===

    /**
     * Отправляет запрос на проверку ARQC, ожидая успешный ответ.
     */
    @Step("Запрос на проверку ARQC")
    public ArpcResponse verifyArqc(ArqcVerifyRequest request) {
        return httpClient.send(request, ArpcResponse.class);
    }

    /**
     * Отправляет запрос на проверку ARQC, ожидая ошибку.
     */
    @Step("Запрос на проверку ARQC")
    public ErrorResponse verifyArqcError(ArqcVerifyRequest request) {
        return httpClient.send(request);
    }

    // === Методы для работы с PIN-кодами ===

    /**
     * Отправляет запрос на изменение ПИН-кода, ожидая успешный ответ.
     */
    @Step("Запрос на изменение PIN")
    public PinChangeResponse changePin(PinChangeRequest request) {
        return httpClient.send(request, PinChangeResponse.class);
    }

    /**
     * Отправляет запрос на изменение ПИН-кода, ожидая ошибку.
     */
    @Step("Запрос на изменение PIN")
    public ErrorResponse changePinError(PinChangeRequest request) {
        return httpClient.send(request);
    }

    /**
     * Отправляет запрос на шифрование ПИН-кода, ожидая успешный ответ.
     */
    @Step("Запрос на шифрование PIN")
    public PinEncryptResponse encryptPin(PinEncryptRequest request) {
        return httpClient.send(request, PinEncryptResponse.class);
    }

    /**
     * Отправляет запрос на шифрование ПИН-кода, ожидая ошибку.
     */
    @Step("Запрос на шифрование PIN")
    public ErrorResponse encryptPinError(PinEncryptRequest request) {
        return httpClient.send(request);
    }

    /**
     * Отправляет запрос на проверку PIN-кода, ожидая успешный ответ.
     */
    @Step("Запрос на проверку PIN")
    public PinVerifyResponse verifyPin(PinVerifyRequest request) {
        return httpClient.send(request, PinVerifyResponse.class);
    }

    /**
     * Отправляет запрос на проверку PIN-кода, ожидая ошибку.
     */
    @Step("Запрос на проверку PIN")
    public ErrorResponse verifyPinError(PinVerifyRequest request) {
        return httpClient.send(request);
    }

    /**
     * Отправляет запрос на трансляцию PIN-кода, ожидая успешный ответ.
     */
    @Step("Запрос на трансляцию PIN")
    public PinTranslateResponse translatePin(PinTranslateRequest request) {
        return httpClient.send(request, PinTranslateResponse.class);
    }

    /**
     * Отправляет запрос на трансляцию PIN-кода, ожидая ошибку.
     */
    @Step("Запрос на трансляцию PIN")
    public ErrorResponse translatePinError(PinTranslateRequest request) {
        return httpClient.send(request);
    }
}