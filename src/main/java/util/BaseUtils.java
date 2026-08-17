package util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.postgresql.core.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.Cipher;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Random;

/**
 * Утилитный класс с общими методами.
 */
public class BaseUtils {

    private static final Logger logger = LoggerFactory.getLogger(BaseUtils.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();
    private static final Random random = new Random();
    private static final String PUBLIC_KEY_PATH = "/public_key.pem";
    private static final int PIN_LENGTH = 4;

    /**
     * Форматирует JSON-строку для красивого вывода.
     *
     * @param jsonString Строка JSON в исходном формате
     * @param objectMapper Объект ObjectMapper для форматирования
     * @return Отформатированная JSON-строка или исходная строка в случае ошибки
     */
    public static String prettyPrintJson(String jsonString, ObjectMapper objectMapper) {
        if (jsonString == null || jsonString.trim().isEmpty()) {
            return jsonString;
        }

        try {
            // Преобразуем строку в объект Jackson
            Object json = objectMapper.readValue(jsonString, Object.class);
            return objectMapper.writeValueAsString(json);
        } catch (IOException e) {
            // Если не удалось распарсить JSON, возвращаем исходную строку
            logger.debug("Не удалось отформатировать JSON: {}", e.getMessage());
            return jsonString;
        }
    }

    /**
     * Генерирует случайный PIN-код.
     */
    public static String generateRandomPin() {
        StringBuilder sb = new StringBuilder(PIN_LENGTH);
        for (int i = 0; i < PIN_LENGTH; i++) {
            sb.append(random.nextInt(10)); // Добавляем случайную цифру от 0 до 9
        }

        return sb.toString();
    }

    /**
     * Генерирует пин-блок путем шифрования PIN-кода публичным ключом RSA.
     *
     * @param pin PIN-код для шифрования
     * @return Зашифрованный пин-блок в формате Base64
     */
    public static String generatePinBlock(String pin) {
        try {
            // Загружаем публичный ключ
            PublicKey publicKey = loadPublicKey();

            // Шифруем пин-код
            Cipher cipher = Cipher.getInstance("RSA");
            cipher.init(Cipher.ENCRYPT_MODE, publicKey);
            byte[] encryptedBytes = cipher.doFinal(pin.getBytes());

            // Кодируем результат в Base64
            return Base64.getEncoder().encodeToString(encryptedBytes);
        } catch (Exception e) {
            logger.error("Ошибка при генерации пин-блока: {}", e.getMessage(), e);
            throw new RuntimeException("Не удалось сгенерировать пин-блок", e);
        }
    }

    /**
     * Загружает публичный ключ RSA из ресурсов.
     *
     * @return Публичный ключ RSA
     */
    private static PublicKey loadPublicKey() {
        try (InputStream keyStream = BaseUtils.class.getResourceAsStream(PUBLIC_KEY_PATH)) {
            if (keyStream == null) {
                throw new IOException("Файл публичного ключа не найден: " + PUBLIC_KEY_PATH);
            }

            // Читаем содержимое PEM-файла
            byte[] keyBytes = keyStream.readAllBytes();
            String pemContent = new String(keyBytes);

            // Извлекаем содержимое ключа из PEM-формата
            String publicKeyPEM = pemContent
                    .replace("-----BEGIN PUBLIC KEY-----", "")
                    .replace("-----END PUBLIC KEY-----", "")
                    .replaceAll("\\s", "");

            // Декодируем Base64 и создаем PublicKey
            byte[] decodedKey = Base64.getDecoder().decode(publicKeyPEM);
            X509EncodedKeySpec spec = new X509EncodedKeySpec(decodedKey);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            return keyFactory.generatePublic(spec);
        } catch (Exception e) {
            logger.error("Ошибка при загрузке публичного ключа: {}", e.getMessage(), e);
            throw new RuntimeException("Не удалось загрузить публичный ключ", e);
        }
    }

    /**
     * Загрузчик JSON-схем.
     */
    public static JsonNode loadSchema(String schemaPath) {
        try (InputStream schemaStream = Utils.class.getClassLoader().getResourceAsStream(schemaPath)) {
            if (schemaStream == null) {
                throw new IOException("Не найден файл схемы: " + schemaPath);
            }
            return objectMapper.readTree(schemaStream);
        } catch (IOException e) {
            throw new RuntimeException("Ошибка загрузки JSON-схемы: " + schemaPath, e);
        }
    }
}