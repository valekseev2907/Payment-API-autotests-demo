package http.model.pin;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Модель ответа на запрос трансляции PIN-кода
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PinTranslateResponse {
    
    private String translatedPin; // Транслированный PIN-код

    @JsonIgnore
    private int httpCode;
}