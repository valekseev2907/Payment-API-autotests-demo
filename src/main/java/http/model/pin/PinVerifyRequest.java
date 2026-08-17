package http.model.pin;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Модель запроса на проверку PIN-кода
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PinVerifyRequest {

    private String cryptType; // Метод, которым зашифрован ПИН
    private String pan; // PAN карты
    private Integer acquirerId; // Acquirer ID
    private String pinSecInfo; // KSN
    private String pinBlock; // PIN-блок
}