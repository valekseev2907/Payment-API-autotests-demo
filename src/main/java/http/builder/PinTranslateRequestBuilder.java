package http.builder;

import http.model.pin.PinTranslateRequest;

public class PinTranslateRequestBuilder {

    private static final String DEFAULT_PAN = "9999990000000000002";
    private static final Integer DEFAULT_ACQUIRER_ID = 4000;
    private static final Integer DEFAULT_ISSUER_ID = 4091;
    private static final String DEFAULT_PIN_SEC_INFO = "0123456789ABCDEF";
    private static final String DEFAULT_PIN_BLOCK = "0011223344556677";

    /**
     * Создает запрос трансляции ПИН-кода.
     */
    public static PinTranslateRequest create() {
        return PinTranslateRequest.builder()
                .pan(DEFAULT_PAN)
                .acquirerId(DEFAULT_ACQUIRER_ID)
                .issuerId(DEFAULT_ISSUER_ID)
                .pinSecInfo(DEFAULT_PIN_SEC_INFO)
                .pinBlock(DEFAULT_PIN_BLOCK)
                .build();
    }

    /**
     * Создает пустой запрос.
     */
    public static PinTranslateRequest createEmptyRequest() {
        return PinTranslateRequest.builder().build();
    }
}
