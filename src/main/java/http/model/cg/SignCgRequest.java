package http.model.cg;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Модель запроса на подпись криптограммы
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SignCgRequest {

    private String cryptogram; // Криптограмма на подпись
    private Long cardNum; // Номер карты
    private Integer cardPsn; // Идентификатор перевыпуска карты
    private Integer cardTransactionNum; // Номер транзакции по карте
    private String cardChallenge; // Challenge из IDD (Issuer Application Data)
}