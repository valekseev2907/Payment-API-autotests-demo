package http.model.arqc;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Модель ответа на запрос проверки ARQC
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArpcResponse {
    
    private String arpc; // ARPC (Authorization Response Cryptogram)

    @JsonIgnore
    private int httpCode;
}