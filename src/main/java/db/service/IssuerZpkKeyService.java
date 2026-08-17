package db.service;

import db.client.CustomDbClient;
import db.entity.IssuerZpkKeyEntity;
import db.repository.IssuerZpkKeyRepository;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;

/**
 * Сервис для работы с ZPK ключами эмитентов.
 */
public class IssuerZpkKeyService {

    private static final Logger logger = LoggerFactory.getLogger(IssuerZpkKeyService.class);
    private final IssuerZpkKeyRepository repository;

    public IssuerZpkKeyService(CustomDbClient customDbClient) {
        this.repository = new IssuerZpkKeyRepository(customDbClient);
    }

    /**
     * Добавляет новый ZPK ключ для эмитента.
     */
    @Step("Вставка записи Issuer ZPK")
    public void addIssuerZpkKey(Integer acquirerId, String zpkLmk, String zpkLmkKcv) {
        // Проверяем наличие записи для данного эквайера
        if (repository.existsByAcquirerId(acquirerId)) {
            logger.warn("ZPK ключ для эмитента с ID эквайера {} уже существует", acquirerId);
            return;
        }

        IssuerZpkKeyEntity entity = new IssuerZpkKeyEntity();
        entity.setAcquirerId(acquirerId);
        entity.setZpkLmk(zpkLmk);
        entity.setZpkLmkKcv(zpkLmkKcv);
        entity.setStartDateTime(LocalDateTime.now());
        entity.setExpirationDateTime(LocalDateTime.now().plusYears(1));
        entity.setCreatedAt(LocalDateTime.now());

        // Сохраняем запись
        repository.save(entity);
        logger.info("Добавлен ZPK ключ для эмитента с ID эквайера {}", acquirerId);
    }

    /**
     * Удаляет ZPK ключ для эмитента.
     */
    @Step("Удаление записи Issuer ZPK")
    public void deleteIssuerZpkKey(Integer acquirerId) {
        boolean deleted = repository.deleteByAcquirerId(acquirerId);
        
        if (deleted) {
            logger.info("Удален ZPK ключ для эмитента с ID эквайера {}", acquirerId);
        } else {
            logger.warn("ZPK ключ для эмитента с ID эквайера {} не найден", acquirerId);
        }
    }
}