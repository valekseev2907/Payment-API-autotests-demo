package http.builder;

import http.model.cg.SignCgRequest;

public class SignCgRequestBuilder {

    private static final String DEFAULT_CRYPTOGRAM = "80087C071800001388000001F4";
    private static final Long DEFAULT_CARD_NUM = 1005999888L;
    private static final Integer DEFAULT_CARD_PSN = 0;
    private static final Integer DEFAULT_CARD_TRANSACTION_NUM = 7;
    private static final String DEFAULT_CARD_CHALLENGE = "E0F34C860D";

    /**
     * Создает запрос на подпись криптограммы.
     */
    public static SignCgRequest create() {
        return SignCgRequest.builder()
                .cryptogram(DEFAULT_CRYPTOGRAM)
                .cardNum(DEFAULT_CARD_NUM)
                .cardPsn(DEFAULT_CARD_PSN)
                .cardTransactionNum(DEFAULT_CARD_TRANSACTION_NUM)
                .cardChallenge(DEFAULT_CARD_CHALLENGE)
                .build();
    }

    /**
     * Создает пустой запрос.
     */
    public static SignCgRequest createEmptyRequest() {
        return SignCgRequest.builder().build();
    }
}