package config;

import com.fasterxml.jackson.databind.JsonNode;
import db.client.CustomDbClient;
import db.client.DbClientFactory;
import db.enums.*;
import http.client.CustomHttpClient;
import http.client.HttpClientFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import util.BaseUtils;
import util.DbManager;
import util.HttpManager;

/**
 * Базовый класс для тестов с настройкой окружения
 */
public class BaseTest {

    protected static CustomHttpClient httpClient;
    protected static CustomDbClient dbClient;
    protected static HttpManager httpManager;
    protected static DbManager dbManager;

    public static final String POSITIVE = "Позитивный кейс";
    public static final String NEGATIVE = "Негативный кейс";

    protected static final JsonNode ERROR_RESPONSE_SCHEMA = BaseUtils.loadSchema("schemas/error-response.schema.json");
    protected static final JsonNode SIGN_CG_RESPONSE_SCHEMA = BaseUtils.loadSchema("schemas/sign-cg-response.schema.json");
    protected static final JsonNode ARQC_VERIFY_RESPONSE_SCHEMA = BaseUtils.loadSchema("schemas/arqc-verify-response.schema.json");
    protected static final JsonNode PIN_ENCRYPT_RESPONSE_SCHEMA = BaseUtils.loadSchema("schemas/pin-encrypt-response.schema.json");
    protected static final JsonNode PIN_TRANSLATE_RESPONSE_SCHEMA = BaseUtils.loadSchema("schemas/pin-translate-response.schema.json");

    /**
     * Настройка тестового окружения
     */
    private static void setupTestEnvironment() {
        dbManager.addMasterKeys(MasterKeyData.TEST_KEY_1);
        dbManager.addCardIssued(CardIssuedData.TEST_CARD_1);
        dbManager.addCardPinLmk(CardPinLmkData.TEST_PIN_1, CardPinLmkData.TEST_PIN_2);
        dbManager.addAcquirerZpkKeys(AcquirerZpkKeyData.TEST_ACQUIRER_ZPK_1);
        dbManager.addIssuerBdkKeys(IssuerBdkKeyData.TEST_ISSUER_BDK_1, IssuerBdkKeyData.TEST_ISSUER_BDK_2);
        dbManager.addIssuerZpkKeys(IssuerZpkKeyData.TEST_ISSUER_ZPK_1, IssuerZpkKeyData.TEST_ISSUER_ZPK_2);
    }

    @BeforeAll
    public static void setUp() {
        httpClient = HttpClientFactory.createHttpClient();
        dbClient = DbClientFactory.createDbClient();

        httpManager = new HttpManager(httpClient);
        dbManager = new DbManager(dbClient);
        setupTestEnvironment();
    }

    /**
     * Очистка тестового окружения
     */
    private static void cleanupTestEnvironment() {
        dbManager.deleteMasterKeys(MasterKeyData.TEST_KEY_1);
        dbManager.deleteCardIssued(CardIssuedData.TEST_CARD_1);
        dbManager.deleteCardPinLmk(CardPinLmkData.TEST_PIN_1, CardPinLmkData.TEST_PIN_2);
        dbManager.deleteAcquirerZpkKeys(AcquirerZpkKeyData.TEST_ACQUIRER_ZPK_1);
        dbManager.deleteIssuerBdkKeys(IssuerBdkKeyData.TEST_ISSUER_BDK_1, IssuerBdkKeyData.TEST_ISSUER_BDK_2);
        dbManager.deleteIssuerZpkKeys(IssuerZpkKeyData.TEST_ISSUER_ZPK_1, IssuerZpkKeyData.TEST_ISSUER_ZPK_2);
    }

    @AfterAll
    public static void cleanUp() {
        cleanupTestEnvironment();

        dbClient.close();
    }
}