package http.model.cg;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Модель ответа на запрос подписи криптограммы
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SignCgResponse {

    private String issuerScript; // Скрипт эмитента

    @JsonIgnore
    private int httpCode;
}