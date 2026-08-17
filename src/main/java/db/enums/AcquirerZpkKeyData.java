package db.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum AcquirerZpkKeyData {

    TEST_ACQUIRER_ZPK_1(1001, "00112233445566778899AABBCCDDEEFF", "000000");
    
    private final Integer issuerId;
    private final String zpkLmk;
    private final String zpkLmkKcv;
}
