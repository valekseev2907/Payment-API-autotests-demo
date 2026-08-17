package db.repository;

import db.client.CustomDbClient;
import db.entity.CiCardIssuedEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CiCardIssuedRepository {

    private static final Logger logger = LoggerFactory.getLogger(CiCardIssuedRepository.class);
    private final CustomDbClient customDbClient;

    public CiCardIssuedRepository(CustomDbClient customDbClient) {
        this.customDbClient = customDbClient;
    }

    /**
     * Проверяет существование записи с указанными параметрами
     */
    public boolean exists(Integer issuerId, Integer filialId, Long cardNum) {
        try (EntityManager em = customDbClient.createEntityManager()) {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Long> query = cb.createQuery(Long.class);
            Root<CiCardIssuedEntity> root = query.from(CiCardIssuedEntity.class);

            Predicate condition = cb.and(
                    cb.equal(root.get("issuerId"), issuerId),
                    cb.equal(root.get("filialId"), filialId),
                    cb.equal(root.get("carNum"), cardNum)
            );

            query.select(cb.count(root)).where(condition);

            Long count = em.createQuery(query).getSingleResult();
            return count > 0;
        } catch (Exception e) {
            logger.error("Ошибка при проверке существования выпущенной карты: {}", e.getMessage());
            throw new RuntimeException("Не удалось проверить существование выпущенной карты", e);
        }
    }

    /**
     * Сохраняет новую запись в базу данных
     */
    public void save(CiCardIssuedEntity entity) {
        EntityManager em = customDbClient.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            logger.error("Ошибка при сохранении выпущенной карты: {}", e.getMessage());
            throw new RuntimeException("Не удалось сохранить выпущенную карту", e);
        } finally {
            em.close();
        }
    }

    /**
     * Находит запись по ключевым параметрам
     *
     * @return найденную сущность или null, если запись не найдена
     */
    public CiCardIssuedEntity findByKeys(Integer issuerId, Integer filialId, Long cardNum) {
        try (EntityManager em = customDbClient.createEntityManager()) {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<CiCardIssuedEntity> query = cb.createQuery(CiCardIssuedEntity.class);
            Root<CiCardIssuedEntity> root = query.from(CiCardIssuedEntity.class);

            Predicate condition = cb.and(
                    cb.equal(root.get("issuerId"), issuerId),
                    cb.equal(root.get("filialId"), filialId),
                    cb.equal(root.get("carNum"), cardNum)
            );

            query.where(condition);

            try {
                return em.createQuery(query).getSingleResult();
            } catch (NoResultException e) {
                return null;
            }
        } catch (Exception e) {
            logger.error("Ошибка при поиске выпущенной карты: {}", e.getMessage());
            throw new RuntimeException("Не удалось найти выпущенную карту", e);
        }
    }

    /**
     * Удаляет запись с указанными параметрами
     *
     * @return true, если запись была найдена и удалена
     */
    public boolean delete(Integer issuerId, Integer filialId, Long cardNum) {
        EntityManager em = customDbClient.createEntityManager();
        try {
            em.getTransaction().begin();

            CiCardIssuedEntity entity = findByKeys(issuerId, filialId, cardNum);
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
            logger.error("Ошибка при удалении выпущенной карты: {}", e.getMessage());
            throw new RuntimeException("Не удалось удалить выпущенную карту", e);
        } finally {
            em.close();
        }
    }
}