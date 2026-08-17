package util;

import db.client.CustomDbClient;
import db.enums.*;
import db.service.*;

/**
 * Менеджер для работы с базой данных.
 */
public class DbManager {

    private final CiIssMasterKeyService ciIssMasterKeyService;
    private final CiCardIssuedService ciCardIssuedService;
    private final CardPinLmkService cardPinLmkService;
    private final AcquirerZpkKeyService acquirerZpkKeyService;
    private final IssuerBdkKeyService issuerBdkKeyService;
    private final IssuerZpkKeyService issuerZpkKeyService;

    public DbManager(CustomDbClient customDbClient) {
        this.ciIssMasterKeyService = new CiIssMasterKeyService(customDbClient);
        this.ciCardIssuedService = new CiCardIssuedService(customDbClient);
        this.cardPinLmkService = new CardPinLmkService(customDbClient);
        this.acquirerZpkKeyService = new AcquirerZpkKeyService(customDbClient);
        this.issuerBdkKeyService = new IssuerBdkKeyService(customDbClient);
        this.issuerZpkKeyService = new IssuerZpkKeyService(customDbClient);
    }

    // --- Методы для работы с мастер-ключами ---

    /**
     * Добавляет мастер-ключи
     * При вызове без параметров добавляет все мастер-ключи
     */
    public void addMasterKeys(MasterKeyData... masterKeyDataArray) {
        if (masterKeyDataArray.length == 0) {
            masterKeyDataArray = MasterKeyData.values();
        }

        for (MasterKeyData masterKeyData : masterKeyDataArray) {
            ciIssMasterKeyService.addMasterKey(
                    masterKeyData.getIssuerId(),
                    masterKeyData.getFilialId(),
                    masterKeyData.getKeyId(),
                    masterKeyData.getAcImkLmk(),
                    masterKeyData.getCgImkLmk(),
                    masterKeyData.getEncImkLmk(),
                    masterKeyData.getAcImkKcv(),
                    masterKeyData.getCgImkKcv(),
                    masterKeyData.getEncImkKcv(),
                    masterKeyData.getZpkAsLmk(),
                    masterKeyData.getZpkAsKcv()
            );
        }
    }

    /**
     * Удаляет мастер-ключи
     * При вызове без параметров удаляет все мастер-ключи
     */
    public void deleteMasterKeys(MasterKeyData... masterKeyDataArray) {
        if (masterKeyDataArray.length == 0) {
            masterKeyDataArray = MasterKeyData.values();
        }

        for (MasterKeyData masterKeyData : masterKeyDataArray) {
            ciIssMasterKeyService.deleteMasterKey(
                    masterKeyData.getIssuerId(),
                    masterKeyData.getFilialId(),
                    masterKeyData.getKeyId()
            );
        }
    }

    // --- Методы для работы с выпущенными картами ---

    /**
     * Добавляет выпущенные карты
     * При вызове без параметров добавляет все выпущенные карты
     */
    public void addCardIssued(CardIssuedData... cardIssuedDataArray) {
        if (cardIssuedDataArray.length == 0) {
            cardIssuedDataArray = CardIssuedData.values();
        }

        for (CardIssuedData cardIssuedData : cardIssuedDataArray) {
            ciCardIssuedService.addCardIssued(
                    cardIssuedData.getIssuerId(),
                    cardIssuedData.getFilialId(),
                    cardIssuedData.getCardNum(),
                    cardIssuedData.getPsn(),
                    cardIssuedData.getStatus(),
                    cardIssuedData.getIdCiIssMasterKey()
            );
        }
    }

    /**
     * Удаляет выпущенные карты
     * При вызове без параметров удаляет все выпущенные карты
     */
    public void deleteCardIssued(CardIssuedData... cardIssuedDataArray) {
        if (cardIssuedDataArray.length == 0) {
            cardIssuedDataArray = CardIssuedData.values();
        }

        for (CardIssuedData cardIssuedData : cardIssuedDataArray) {
            ciCardIssuedService.deleteCardIssued(
                    cardIssuedData.getIssuerId(),
                    cardIssuedData.getFilialId(),
                    cardIssuedData.getCardNum()
            );
        }
    }

    // --- Методы для работы с PIN LMK карт ---

    /**
     * Добавляет PIN LMK карт
     * При вызове без параметров добавляет все PIN LMK карт
     */
    public void addCardPinLmk(CardPinLmkData... cardPinLmkDataArray) {
        if (cardPinLmkDataArray.length == 0) {
            cardPinLmkDataArray = CardPinLmkData.values();
        }

        for (CardPinLmkData cardPinLmkData : cardPinLmkDataArray) {
            cardPinLmkService.addCardPinLmk(
                    cardPinLmkData.getPan(),
                    cardPinLmkData.getPinLmk(),
                    cardPinLmkData.getPtc()
            );
        }
    }

    /**
     * Удаляет PIN LMK карты
     * При вызове без параметров удаляет все PIN LMK
     */
    public void deleteCardPinLmk(CardPinLmkData... cardPinLmkDataArray) {
        if (cardPinLmkDataArray.length == 0) {
            cardPinLmkDataArray = CardPinLmkData.values();
        }

        for (CardPinLmkData cardPinLmkData : cardPinLmkDataArray) {
            cardPinLmkService.deleteCardPinLmk(cardPinLmkData.getPan());
        }
    }

    // --- Методы для работы с ZPK ключами эквайера ---

    /**
     * Добавляет ZPK ключи эквайера
     * При вызове без параметров добавляет все ZPK ключи эквайера
     */
    public void addAcquirerZpkKeys(AcquirerZpkKeyData... acquirerZpkKeyDataArray) {
        if (acquirerZpkKeyDataArray.length == 0) {
            acquirerZpkKeyDataArray = AcquirerZpkKeyData.values();
        }

        for (AcquirerZpkKeyData acquirerZpkKeyData : acquirerZpkKeyDataArray) {
            acquirerZpkKeyService.addAcquirerZpkKey(
                    acquirerZpkKeyData.getIssuerId(),
                    acquirerZpkKeyData.getZpkLmk(),
                    acquirerZpkKeyData.getZpkLmkKcv()
            );
        }
    }

    /**
     * Удаляет ZPK ключи эквайера
     * При вызове без параметров удаляет все ZPK ключи эквайера
     */
    public void deleteAcquirerZpkKeys(AcquirerZpkKeyData... acquirerZpkKeyDataArray) {
        if (acquirerZpkKeyDataArray.length == 0) {
            acquirerZpkKeyDataArray = AcquirerZpkKeyData.values();
        }

        for (AcquirerZpkKeyData acquirerZpkKeyData : acquirerZpkKeyDataArray) {
            acquirerZpkKeyService.deleteAcquirerZpkKey(acquirerZpkKeyData.getIssuerId());
        }
    }

    // --- Методы для работы с BDK ключами эмитента ---

    /**
     * Добавляет BDK ключи эмитента
     * При вызове без параметров добавляет все BDK ключи эмитента
     */
    public void addIssuerBdkKeys(IssuerBdkKeyData... issuerBdkKeyDataArray) {
        if (issuerBdkKeyDataArray.length == 0) {
            issuerBdkKeyDataArray = IssuerBdkKeyData.values();
        }

        for (IssuerBdkKeyData issuerBdkKeyData : issuerBdkKeyDataArray) {
            issuerBdkKeyService.addIssuerBdkKey(
                    issuerBdkKeyData.getAcquirerId(),
                    issuerBdkKeyData.getBdkLmk(),
                    issuerBdkKeyData.getBdkLmkKcv()
            );
        }
    }

    /**
     * Удаляет BDK ключи эмитента
     * При вызове без параметров удаляет все BDK ключи эмитента
     */
    public void deleteIssuerBdkKeys(IssuerBdkKeyData... issuerBdkKeyDataArray) {
        if (issuerBdkKeyDataArray.length == 0) {
            issuerBdkKeyDataArray = IssuerBdkKeyData.values();
        }

        for (IssuerBdkKeyData issuerBdkKeyData : issuerBdkKeyDataArray) {
            issuerBdkKeyService.deleteIssuerBdkKey(issuerBdkKeyData.getAcquirerId());
        }
    }

    // --- Методы для работы с ZPK ключами эмитента ---

    /**
     * Добавляет ZPK ключи эмитента
     * При вызове без параметров добавляет все ZPK ключи эмитента
     */
    public void addIssuerZpkKeys(IssuerZpkKeyData... issuerZpkKeyDataArray) {
        if (issuerZpkKeyDataArray.length == 0) {
            issuerZpkKeyDataArray = IssuerZpkKeyData.values();
        }

        for (IssuerZpkKeyData issuerZpkKeyData : issuerZpkKeyDataArray) {
            issuerZpkKeyService.addIssuerZpkKey(
                    issuerZpkKeyData.getAcquirerId(),
                    issuerZpkKeyData.getZpkLmk(),
                    issuerZpkKeyData.getZpkLmkKcv()
            );
        }
    }

    /**
     * Удаляет ZPK ключи эмитента
     * При вызове без параметров удаляет все ZPK ключи эмитента
     */
    public void deleteIssuerZpkKeys(IssuerZpkKeyData... issuerZpkKeyDataArray) {
        if (issuerZpkKeyDataArray.length == 0) {
            issuerZpkKeyDataArray = IssuerZpkKeyData.values();
        }

        for (IssuerZpkKeyData issuerZpkKeyData : issuerZpkKeyDataArray) {
            issuerZpkKeyService.deleteIssuerZpkKey(issuerZpkKeyData.getAcquirerId());
        }
    }
}