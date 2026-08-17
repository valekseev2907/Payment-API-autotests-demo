package http.builder;

import http.model.pin.PinVerifyRequest;

public class PinVerifyRequestBuilder {

    private static final String DEFAULT_CRYPT_TYPE = "DUKPT";
    private static final String DEFAULT_PAN = "9999990000000000002";
    private static final Integer DEFAULT_ACQUIRER_ID = 4091;
    private static final String DEFAULT_PIN_SEC_INFO = "0123456789ABCDEF";
    private static final String DEFAULT_PIN_BLOCK = "0011223344556677";

    /**
     * Создает запрос проверки ПИН-кода.
     */
    public static PinVerifyRequest create() {
        return PinVerifyRequest.builder()
                .cryptType(DEFAULT_CRYPT_TYPE)
                .pan(DEFAULT_PAN)
                .acquirerId(DEFAULT_ACQUIRER_ID)
                .pinSecInfo(DEFAULT_PIN_SEC_INFO)
                .pinBlock(DEFAULT_PIN_BLOCK)
                .build();
    }

    /**
     * Создает пустой запрос.
     */
    public static PinVerifyRequest createEmptyRequest() {
        return PinVerifyRequest.builder().build();
    }
}
