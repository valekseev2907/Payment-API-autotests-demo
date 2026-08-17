package http.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import static java.net.HttpURLConnection.HTTP_BAD_REQUEST;
import static java.net.HttpURLConnection.HTTP_INTERNAL_ERROR;

@Getter
@AllArgsConstructor
public enum ServiceError {

    ERR_INTERNAL_SERVER_ERROR(1, HTTP_INTERNAL_ERROR, "Internal server error"),
    ERR_RSA_KEY_STORE(2, HTTP_INTERNAL_ERROR, "Error load keystore"),
    ERR_BAD_REQUEST(3, HTTP_BAD_REQUEST, "Bad request"),
    ERR_DECRYPT_HANDLER_NOT_FOUND(4, HTTP_INTERNAL_ERROR, "Decrypt handler not found"),
    ERR_ISSUER_BDK_KEY_NOT_FOUND(10, HTTP_INTERNAL_ERROR, "BDK key not found"),
    ERR_ISSUER_ZPK_KEY_NOT_FOUND(11, HTTP_INTERNAL_ERROR, "ZPK key not found"),
    ERR_ZPK_LMK_NOT_FOUND(12, HTTP_INTERNAL_ERROR, "The ZPK under which the PIN block is encrypted was not found"),
    ERR_PIN_TRANSLATE_TO_LMK(13, HTTP_INTERNAL_ERROR, "Error during pin change"),
    ERR_PIN_LENGTH_IS_INCORRECT(14, HTTP_BAD_REQUEST, "Pin length must be 4 digit"),
    ERR_PIN_SAVE(15, HTTP_INTERNAL_ERROR, "Pin can't save to DB"),
    ERR_PIN_DECRYPT(16, HTTP_INTERNAL_ERROR, "Error pin decrypt"),
    ERR_UNKNOWN_PAN(17, HTTP_INTERNAL_ERROR, "Unknown PAN. Can't found data to process PIN"),
    ERR_PIN_HSM_PROCESS(18, HTTP_INTERNAL_ERROR, "Error pin process on HSM"),
    ERR_PIN_IS_INCORRECT(20, HTTP_BAD_REQUEST, "Pin verified, but was incorrect"),
    ERR_PIN_BLOCKED(21, HTTP_BAD_REQUEST, "Pin blocked, because of PTC"),
    ERR_ISSUER_KEYS_NOT_FOUND(22, HTTP_BAD_REQUEST, "Issuer keys not found"),
    ERR_INVALID_KEY_LENGTH(23, HTTP_INTERNAL_ERROR, "Invalid Key format in DB"),
    ERR_INCORRECT_ARQC(24, HTTP_BAD_REQUEST, "Incorrect ARQC"),
    ERR_ARQC_HSM_PROCESS(25, HTTP_INTERNAL_ERROR, "Error ARQC process on HSM"),
    ERR_SIGN_CG(26, HTTP_BAD_REQUEST, "Sign cryptogram failed"),
    ERR_SIGN_CG_HSM_PROCESS(27, HTTP_INTERNAL_ERROR, "Error Sign cryptogram process on HSM"),
    ERR_ISSUER_SCRIPT_BUILD_FAILED(28, HTTP_BAD_REQUEST, "IssuerScript build failed"),
    ERR_PIN_ENCRYPT(29, HTTP_BAD_REQUEST, "Failed to encrypt clear PIN"),
    ERR_PIN_ENCRYPT_HSM_PROCESS(30, HTTP_BAD_REQUEST, "Error Encrypt clear PIN process on HSM"),
    ERR_PIN_TRANSLATE(31, HTTP_BAD_REQUEST, "Error translating PIN Block"),
    ERR_PIN_TRANSLATE_HSM_PROCESS(32, HTTP_BAD_REQUEST, "Error PIN Block translate on HSM");

    private final int code;
    private final int httpCode;
    private final String msg;
}