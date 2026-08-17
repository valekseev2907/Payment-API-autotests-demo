package http.model.arqc;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Модель запроса на проверку ARQC
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ArqcVerifyRequest {

    private Long cardNum; // Номер карты
    private Integer cardPsn; // Идентификатор перевыпуска карты
    private Short cardTransactionNum; // Номер транзакции по карте
    private Long unpredictableNumber; // Unpredictable number
    private String cardRawData; // Данные транзакции
    private String cardCertificate; // Сертификат карты
}