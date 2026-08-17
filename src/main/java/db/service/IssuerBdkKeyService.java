package db.service;

import db.client.CustomDbClient;
import db.entity.IssuerBdkKeyEntity;
import db.repository.IssuerBdkKeyRepository;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;

/**
 * Сервис для работы с BDK ключами эмитентов.
 */
public class IssuerBdkKeyService {

    private static final Logger logger = LoggerFactory.getLogger(IssuerBdkKeyService.class);
    private final IssuerBdkKeyRepository repository;

    public IssuerBdkKeyService(CustomDbClient customDbClient) {
        this.repository = new IssuerBdkKeyRepository(customDbClient);
    }

    /**
     * Добавляет новый BDK ключ для эмитента.
     */
    @Step("Вставка записи Issuer BDK")
    public void addIssuerBdkKey(Integer acquirerId, String bdkLmk, String bdkLmkKcv) {
        // Проверяем наличие записи для данного эквайера
        if (repository.existsByAcquirerId(acquirerId)) {
            logger.warn("BDK ключ для эмитента с ID эквайера {} уже существует", acquirerId);
            return;
        }

        IssuerBdkKeyEntity entity = new IssuerBdkKeyEntity();
        entity.setAcquirerId(acquirerId);
        entity.setBdkLmk(bdkLmk);
        entity.setBdkLmkKcv(bdkLmkKcv);
        entity.setStartDateTime(LocalDateTime.now());
        entity.setExpirationDateTime(LocalDateTime.now().plusYears(1));
        entity.setCreatedAt(LocalDateTime.now());

        // Сохраняем запись
        repository.save(entity);
        logger.info("Добавлен BDK ключ для эмитента с ID эквайера {}", acquirerId);
    }

    /**
     * Удаляет BDK ключ для эмитента.
     */
    @Step("Удаление записи Issuer BDK")
    public void deleteIssuerBdkKey(Integer acquirerId) {
        boolean deleted = repository.deleteByAcquirerId(acquirerId);
        
        if (deleted) {
            logger.info("Удален BDK ключ для эмитента с ID эквайера {}", acquirerId);
        } else {
            logger.warn("BDK ключ для эмитента с ID эквайера {} не найден", acquirerId);
        }
    }
}