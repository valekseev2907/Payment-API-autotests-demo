package db.service;

import db.client.CustomDbClient;
import db.entity.CiCardIssuedEntity;
import db.repository.CiCardIssuedRepository;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;

/**
 * Сервис для работы с выпущенными картами.
 */
public class CiCardIssuedService {
    private static final Logger logger = LoggerFactory.getLogger(CiCardIssuedService.class);
    private final CiCardIssuedRepository repository;

    public CiCardIssuedService(CustomDbClient customDbClient) {
        this.repository = new CiCardIssuedRepository(customDbClient);
    }

    /**
     * Добавляет новую выпущенную карту.
     */
    @Step("Вставка записи Card Issued")
    public void addCardIssued(
            Integer issuerId, Integer filialId, Long cardNum,
            Integer psn, Integer status, Integer idCiIssMasterKey) {

        // Проверяем наличие дубликата
        if (repository.exists(issuerId, filialId, cardNum)) {
            logger.warn("Выпущенная карта уже существует: issuerId={}, filialId={}, cardNum={}",
                    issuerId, filialId, cardNum);
            return;
        }

        CiCardIssuedEntity entity = new CiCardIssuedEntity();
        entity.setIssuerId(issuerId);
        entity.setFilialId(filialId);
        entity.setCarNum(cardNum);
        entity.setPsn(psn);
        entity.setStatus(status);
        entity.setStartDate(LocalDateTime.now());
        entity.setExpDate(LocalDateTime.now().plusYears(1));
        entity.setIdCiIssMasterKey(idCiIssMasterKey);
        entity.setTs(LocalDateTime.now());

        // Сохраняем выпущенную карту
        repository.save(entity);
        logger.info("Добавлена выпущенная карта: issuerId={}, filialId={}, cardNum={}",
                issuerId, filialId, cardNum);
    }

    /**
     * Удаляет выпущенную карту с указанными параметрами.
     */
    @Step("Удаление записи Card Issued")
    public void deleteCardIssued(Integer issuerId, Integer filialId, Long cardNum) {
        boolean deleted = repository.delete(issuerId, filialId, cardNum);

        if (deleted) {
            logger.info("Удалена выпущенная карта: issuerId={}, filialId={}, cardNum={}",
                    issuerId, filialId, cardNum);
        } else {
            logger.warn("Выпущенная карта не найдена: issuerId={}, filialId={}, cardNum={}",
                    issuerId, filialId, cardNum);
        }
    }
}