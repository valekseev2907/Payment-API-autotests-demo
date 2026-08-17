package http.model.pin;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Модель запроса на трансляцию PIN-кода
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PinTranslateRequest {
    
    private String pan; // PAN карты
    private Integer acquirerId; // Номер эквайера (Acquirer ID)
    private Integer issuerId; // Номер эмитента (Issuer Id)
    private String pinSecInfo; // KSN
    private String pinBlock; // PIN-блок
}