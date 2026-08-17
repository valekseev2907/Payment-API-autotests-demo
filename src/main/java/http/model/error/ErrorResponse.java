package http.model.error;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

/**
 * Модель ответа с ошибкой
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {

    private int responseCode;
    private String responseMessage;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSSSSSXXX")
    private OffsetDateTime timestamp;

    @JsonIgnore
    private int httpCode;
}