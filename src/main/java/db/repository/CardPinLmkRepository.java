package db.repository;

import db.client.CustomDbClient;
import db.entity.CardPinLmkEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CardPinLmkRepository {

    private static final Logger logger = LoggerFactory.getLogger(CardPinLmkRepository.class);
    private final CustomDbClient customDbClient;

    public CardPinLmkRepository(CustomDbClient customDbClient) {
        this.customDbClient = customDbClient;
    }

    /**
     * Проверяет существование записи по PAN
     */
    public boolean existsByPan(String pan) {
        try (EntityManager em = customDbClient.createEntityManager()) {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Long> query = cb.createQuery(Long.class);
            Root<CardPinLmkEntity> root = query.from(CardPinLmkEntity.class);

            Predicate condition = cb.equal(root.get("pan"), pan);

            query.select(cb.count(root)).where(condition);

            Long count = em.createQuery(query).getSingleResult();
            return count > 0;
        } catch (Exception e) {
            logger.error("Ошибка при проверке существования PIN LMK для карты: {}", e.getMessage());
            throw new RuntimeException("Не удалось проверить существование PIN LMK для карты", e);
        }
    }

    /**
     * Сохраняет новую запись в базу данных
     */
    public void save(CardPinLmkEntity entity) {
        EntityManager em = customDbClient.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            logger.error("Ошибка при сохранении PIN LMK для карты: {}", e.getMessage());
            throw new RuntimeException("Не удалось сохранить PIN LMK для карты", e);
        } finally {
            em.close();
        }
    }

    /**
     * Обновляет существующую запись в базе данных
     */
    public void update(CardPinLmkEntity entity) {
        EntityManager em = customDbClient.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            logger.error("Ошибка при обновлении PIN LMK для карты: {}", e.getMessage());
            throw new RuntimeException("Не удалось обновить PIN LMK для карты", e);
        } finally {
            em.close();
        }
    }

    /**
     * Находит запись по PAN
     *
     * @return найденную сущность или null, если запись не найдена
     */
    public CardPinLmkEntity findByPan(String pan) {
        try (EntityManager em = customDbClient.createEntityManager()) {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<CardPinLmkEntity> query = cb.createQuery(CardPinLmkEntity.class);
            Root<CardPinLmkEntity> root = query.from(CardPinLmkEntity.class);

            Predicate condition = cb.equal(root.get("pan"), pan);

            query.where(condition);

            try {
                return em.createQuery(query).getSingleResult();
            } catch (NoResultException e) {
                return null;
            }
        } catch (Exception e) {
            logger.error("Ошибка при поиске PIN LMK для карты: {}", e.getMessage());
            throw new RuntimeException("Не удалось найти PIN LMK для карты", e);
        }
    }

    /**
     * Удаляет запись по PAN
     *
     * @return true, если запись была найдена и удалена
     */
    public boolean deleteByPan(String pan) {
        EntityManager em = customDbClient.createEntityManager();
        try {
            em.getTransaction().begin();

            CardPinLmkEntity entity = findByPan(pan);
            if (entity == null) {
                em.getTransaction().rollback();
                return false;
            }

            em.remove(entity);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            logger.error("Ошибка при удалении PIN LMK для карты: {}", e.getMessage());
            throw new RuntimeException("Не удалось удалить PIN LMK для карты", e);
        } finally {
            em.close();
        }
    }
}