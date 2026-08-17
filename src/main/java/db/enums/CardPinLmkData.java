package db.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum CardPinLmkData {

    TEST_PIN_1("9999990000000000001", "0000000000001", 3),
    TEST_PIN_2("9999990000000000002", "0000000000002", 3);
    
    private final String pan;
    private final String pinLmk;
    private final Integer ptc;
}
