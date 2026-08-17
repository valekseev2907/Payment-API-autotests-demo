package http.builder;

import http.model.pin.PinChangeRequest;
import util.BaseUtils;

public class PinChangeRequestBuilder {

    private static final String DEFAULT_PAN = "9999990000000000001";

    /**
     * Создает запрос на смену PIN-кода.
     */
    public static PinChangeRequest create() {
        String pin = BaseUtils.generateRandomPin();
        String pinBlock = BaseUtils.generatePinBlock(pin);

        return PinChangeRequest.builder()
                .pan(DEFAULT_PAN)
                .pinBlock(pinBlock)
                .build();
    }

    /**
     * Создает пустой запрос.
     */
    public static PinChangeRequest createEmptyRequest() {
        return PinChangeRequest.builder().build();
    }
}
