package http.builder;

import http.model.arqc.ArqcVerifyRequest;

public class ArqcVerifyRequestBuilder {

    private static final Long DEFAULT_CARD_NUM = 1005999888L;
    private static final Integer DEFAULT_CARD_PSN = 0;
    private static final Short DEFAULT_CARD_TRANSACTION_NUM = 618;
    private static final Long DEFAULT_UNPREDICTABLE_NUMBER = 3457684301L;
    private static final String DEFAULT_CARD_RAW_DATA = "00000000600000000000000006432800008000064324070400CE18134D3C00026A03A430000B000000026903E0F34C860D";
    private static final String DEFAULT_CARD_CERTIFICATE = "3DABC74CD0EC577A";

    /**
     * Создает запрос верификации ARQC.
     */
    public static ArqcVerifyRequest create() {
        return ArqcVerifyRequest.builder()
                .cardNum(DEFAULT_CARD_NUM)
                .cardPsn(DEFAULT_CARD_PSN)
                .cardTransactionNum(DEFAULT_CARD_TRANSACTION_NUM)
                .unpredictableNumber(DEFAULT_UNPREDICTABLE_NUMBER)
                .cardRawData(DEFAULT_CARD_RAW_DATA)
                .cardCertificate(DEFAULT_CARD_CERTIFICATE)
                .build();
    }

    /**
     * Создает пустой запрос.
     */
    public static ArqcVerifyRequest createEmptyRequest() {
        return ArqcVerifyRequest.builder().build();
    }
}