package db.service;

import db.client.CustomDbClient;
import db.entity.AcquirerZpkKeyEntity;
import db.repository.AcquirerZpkKeyRepository;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;

/**
 * Сервис для работы с ZPK ключами эквайеров.
 */
public class AcquirerZpkKeyService {

    private static final Logger logger = LoggerFactory.getLogger(AcquirerZpkKeyService.class);
    private final AcquirerZpkKeyRepository repository;

    public AcquirerZpkKeyService(CustomDbClient customDbClient) {
        this.repository = new AcquirerZpkKeyRepository(customDbClient);
    }

    /**
     * Добавляет новый ZPK ключ для эквайера.
     */
    @Step("Вставка записи Acquirer ZPK")
    public void addAcquirerZpkKey(Integer issuerId, String zpkLmk, String zpkLmkKcv) {
        // Проверяем наличие записи для данного эмитента
        if (repository.existsByIssuerId(issuerId)) {
            logger.warn("ZPK ключ для эквайера с ID {} уже существует", issuerId);
            return;
        }

        AcquirerZpkKeyEntity entity = new AcquirerZpkKeyEntity();
        entity.setIssuerId(issuerId);
        entity.setZpkLmk(zpkLmk);
        entity.setZpkLmkKcv(zpkLmkKcv);
        entity.setStartDateTime(LocalDateTime.now());
        entity.setExpirationDateTime(LocalDateTime.now().plusYears(1));
        entity.setCreatedAt(LocalDateTime.now());

        // Сохраняем запись
        repository.save(entity);
        logger.info("Добавлен ZPK ключ для эквайера с ID {}", issuerId);
    }

    /**
     * Удаляет ZPK ключ для эквайера.
     */
    @Step("Удаление записи Acquirer ZPK")
    public void deleteAcquirerZpkKey(Integer issuerId) {
        boolean deleted = repository.deleteByIssuerId(issuerId);
        
        if (deleted) {
            logger.info("Удален ZPK ключ для эквайера с ID {}", issuerId);
        } else {
            logger.warn("ZPK ключ для эквайера с ID {} не найден", issuerId);
        }
    }
}