package http.model.pin;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Модель ответа на запрос шифрования/изменения ПИН-кода
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PinEncryptResponse {
    
    private String encryptedPin; // Зашифрованный ПИН-код

    @JsonIgnore
    private int httpCode;
}