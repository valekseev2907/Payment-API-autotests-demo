package db.service;

import db.client.CustomDbClient;
import db.entity.CiIssMasterKeyEntity;
import db.repository.CiIssMasterKeyRepository;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;

/**
 * Сервис для работы с мастер-ключами эмитентов.
 */
public class CiIssMasterKeyService {

    private static final Logger logger = LoggerFactory.getLogger(CiIssMasterKeyService.class);
    private final CiIssMasterKeyRepository repository;

    public CiIssMasterKeyService(CustomDbClient customDbClient) {
        this.repository = new CiIssMasterKeyRepository(customDbClient);
    }

    /**
     * Добавляет новый мастер-ключ для эмитента.
     */
    @Step("Вставка записи MK")
    public void addMasterKey(
            Integer issuerId, Integer filialId, Integer keyId,
            String acImkLmk, String cgImkLmk, String encImkLmk,
            String acImkKcv, String cgImkKcv, String encImkKcv,
            String zpkAsImk, String zpkAsKcv) {

        // Проверяем наличие дубликата
        if (repository.exists(issuerId, filialId, keyId)) {
            logger.warn("Мастер-ключ уже существует: issuerId={}, filialId={}, keyId={}",
                    issuerId, filialId, keyId);
            return;
        }

        // Создаем сущность мастер-ключа
        CiIssMasterKeyEntity entity = new CiIssMasterKeyEntity();
        entity.setIssuerId(issuerId);
        entity.setFilialId(filialId);
        entity.setKeyId(keyId);
        entity.setDerivationDate(LocalDateTime.now());
        entity.setExpirationDate(LocalDateTime.now().plusYears(1));
        entity.setAcImkLmk(acImkLmk);
        entity.setCgImkLmk(cgImkLmk);
        entity.setEncImkLmk(encImkLmk);
        entity.setAcImkKcv(acImkKcv);
        entity.setCgImkKcv(cgImkKcv);
        entity.setEncImkKcv(encImkKcv);
        entity.setZpkAsImk(zpkAsImk);
        entity.setZpkAsKcv(zpkAsKcv);
        entity.setTs(LocalDateTime.now());

        // Сохраняем мастер-ключ
        repository.save(entity);
        logger.info("Добавлен мастер-ключ: issuerId={}, filialId={}, keyId={}",
                issuerId, filialId, keyId);
    }

    /**
     * Удаляет мастер-ключ с указанными параметрами.
     */
    @Step("Удаление записи MK")
    public void deleteMasterKey(Integer issuerId, Integer filialId, Integer keyId) {
        boolean deleted = repository.delete(issuerId, filialId, keyId);

        if (deleted) {
            logger.info("Удален мастер-ключ: issuerId={}, filialId={}, keyId={}",
                    issuerId, filialId, keyId);
        } else {
            logger.warn("Мастер-ключ не найден: issuerId={}, filialId={}, keyId={}",
                    issuerId, filialId, keyId);
        }
    }
}