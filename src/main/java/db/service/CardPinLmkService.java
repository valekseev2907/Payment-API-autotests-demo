package db.service;

import db.client.CustomDbClient;
import db.entity.CardPinLmkEntity;
import db.repository.CardPinLmkRepository;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;

/**
 * Сервис для работы с PIN LMK карт.
 */
public class CardPinLmkService {
    private static final Logger logger = LoggerFactory.getLogger(CardPinLmkService.class);
    private final CardPinLmkRepository repository;

    public CardPinLmkService(CustomDbClient customDbClient) {
        this.repository = new CardPinLmkRepository(customDbClient);
    }

    /**
     * Добавляет новый PIN LMK для карты.
     */
    @Step("Вставка записи PIN LMK")
    public void addCardPinLmk(String pan, String pinLmk, Integer ptc) {
        // Проверяем наличие записи для данного PAN
        if (repository.existsByPan(pan)) {
            logger.warn("PIN LMK для карты с PAN {} уже существует", pan);
            return;
        }

        CardPinLmkEntity entity = new CardPinLmkEntity();
        entity.setPan(pan);
        entity.setPinLmk(pinLmk);
        entity.setPtc(ptc);
        entity.setCreatedAt(LocalDateTime.now());

        // Сохраняем запись
        repository.save(entity);
        logger.info("Добавлен PIN LMK для карты с PAN {}", pan);
    }

    /**
     * Получает полную информацию о PIN LMK для карты.
     *
     * @return сущность CardPinLmkEntity или null, если запись не найдена
     */
    public CardPinLmkEntity getCardPinLmkInfo(String pan) {
        return repository.findByPan(pan);
    }

    /**
     * Инкрементирует счетчик транзакций PIN (PTC).
     * 
     * @return обновленное значение PTC
     */
    @Step("Обновление счетчика PTC")
    public Integer incrementPtc(String pan) {
        CardPinLmkEntity entity = repository.findByPan(pan);
        
        if (entity == null) {
            logger.warn("PIN LMK для карты с PAN {} не найден, невозможно инкрементировать PTC", pan);
            return null;
        }
        
        Integer currentPtc = entity.getPtc();
        Integer newPtc = currentPtc == null ? 1 : currentPtc + 1;
        
        entity.setPtc(newPtc);
        entity.setUpdatedAt(LocalDateTime.now());
        
        repository.update(entity);
        logger.info("Инкрементирован PTC для карты с PAN {}: {} -> {}", pan, currentPtc, newPtc);
        
        return newPtc;
    }

    /**
     * Удаляет PIN LMK для карты.
     */
    @Step("Удаление записи PIN LMK")
    public void deleteCardPinLmk(String pan) {
        boolean deleted = repository.deleteByPan(pan);

        if (deleted) {
            logger.info("Удален PIN LMK для карты с PAN {}", pan);
        } else {
            logger.warn("PIN LMK для карты с PAN {} не найден", pan);
        }
    }
}