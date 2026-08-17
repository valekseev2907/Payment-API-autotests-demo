package db.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum CardIssuedData {

    TEST_CARD_1(1001, 0, 1001000001L, 0, 5, 1),
    TEST_CARD_2(2001, 1, 2001000001L, 0, 5, 2);
    
    private final Integer issuerId;
    private final Integer filialId;
    private final Long cardNum;
    private final Integer psn;
    private final Integer status;
    private final Integer idCiIssMasterKey;
}
