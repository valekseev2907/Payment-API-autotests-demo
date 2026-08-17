package db.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum MasterKeyData {

    TEST_KEY_1(1001, 0, 1,
            "00112233445566778899AABBCCDDEEFF", "112233445566778899AABBCCDDEEFF00", "2233445566778899AABBCCDDEEFF0011",
            "000000", "000000", "000000",
            "33445566778899AABBCCDDEEFF001122", "000000"),
    
    TEST_KEY_2(2001, 1, 2,
            "FFEEDDCCBBAA99887766554433221100", "EEDDCCBBAA99887766554433221100FF", "DDCCBBAA99887766554433221100FFEE",
            "000000", "000000", "000000",
            "CCBBAA99887766554433221100FFEEDD", "000000");
    
    private final Integer issuerId;
    private final Integer filialId;
    private final Integer keyId;
    private final String acImkLmk;
    private final String cgImkLmk;
    private final String encImkLmk;
    private final String acImkKcv;
    private final String cgImkKcv;
    private final String encImkKcv;
    private final String zpkAsLmk;
    private final String zpkAsKcv;
}
