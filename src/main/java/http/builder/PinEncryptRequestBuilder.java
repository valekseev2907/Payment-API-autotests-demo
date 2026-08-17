package http.builder;

import http.model.pin.PinEncryptRequest;

public class PinEncryptRequestBuilder {

    private static final String DEFAULT_PAN = "9999990000000000001";
    private static final String DEFAULT_PIN = "1234";

    /**
     * Создает запрос шифрования ПИН-кода.
     */
    public static PinEncryptRequest create() {
        return PinEncryptRequest.builder()
                .pan(DEFAULT_PAN)
                .pin(DEFAULT_PIN)
                .build();
    }

    /**
     * Создает пустой запрос.
     */
    public static PinEncryptRequest createEmptyRequest() {
        return PinEncryptRequest.builder().build();
    }
}
