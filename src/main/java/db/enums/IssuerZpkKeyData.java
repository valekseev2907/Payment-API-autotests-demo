package db.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum IssuerZpkKeyData {

    TEST_ISSUER_ZPK_1(1001, "00112233445566778899AABBCCDDEEFF", "000000"),
    TEST_ISSUER_ZPK_2(2001, "FFEEDDCCBBAA99887766554433221100", "000000");
    
    private final Integer acquirerId;
    private final String zpkLmk;
    private final String zpkLmkKcv;
}
