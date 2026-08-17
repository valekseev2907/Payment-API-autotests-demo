package http.model.pin;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Модель ответа на запрос изменения PIN-кода.
 * В текущей версии API ответ пустой, возвращается только HTTP-код 200 при успешной операции.
 */
@Data
@NoArgsConstructor
public class PinChangeResponse {

    @JsonIgnore
    private int httpCode;

    @JsonIgnore
    private boolean hasBody = false;
}