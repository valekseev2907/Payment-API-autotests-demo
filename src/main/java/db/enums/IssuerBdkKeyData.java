package db.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum IssuerBdkKeyData {

    TEST_ISSUER_BDK_1(1001, "00112233445566778899AABBCCDDEEFF", "000000"),
    TEST_ISSUER_BDK_2(2001, "FFEEDDCCBBAA99887766554433221100", "000000");
    
    private final Integer acquirerId;
    private final String bdkLmk;
    private final String bdkLmkKcv;
}
