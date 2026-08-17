package db.repository;

import db.client.CustomDbClient;
import db.entity.CiIssMasterKeyEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CiIssMasterKeyRepository {

    private static final Logger logger = LoggerFactory.getLogger(CiIssMasterKeyRepository.class);
    private final CustomDbClient customDbClient;

    public CiIssMasterKeyRepository(CustomDbClient customDbClient) {
        this.customDbClient = customDbClient;
    }

    /**
     * Проверяет существование записи с указанными параметрами
     */
    public boolean exists(Integer issuerId, Integer filialId, Integer keyId) {
        try (EntityManager em = customDbClient.createEntityManager()) {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Long> query = cb.createQuery(Long.class);
            Root<CiIssMasterKeyEntity> root = query.from(CiIssMasterKeyEntity.class);

            Predicate condition = cb.and(
                    cb.equal(root.get("issuerId"), issuerId),
                    cb.equal(root.get("filialId"), filialId),
                    cb.equal(root.get("keyId"), keyId)
            );

            query.select(cb.count(root)).where(condition);

            Long count = em.createQuery(query).getSingleResult();
            return count > 0;
        } catch (Exception e) {
            logger.error("Ошибка при проверке существования мастер-ключа: {}", e.getMessage());
            throw new RuntimeException("Не удалось проверить существование мастер-ключа", e);
        }
    }

    /**
     * Сохраняет новую запись в базу данных
     */
    public void save(CiIssMasterKeyEntity entity) {
        EntityManager em = customDbClient.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            logger.error("Ошибка при сохранении мастер-ключа: {}", e.getMessage());
            throw new RuntimeException("Не удалось сохранить мастер-ключ", e);
        } finally {
            em.close();
        }
    }

    /**
     * Находит запись по ключевым параметрам
     *
     * @return найденную сущность или null, если запись не найдена
     */
    public CiIssMasterKeyEntity findByKeys(Integer issuerId, Integer filialId, Integer keyId) {
        try (EntityManager em = customDbClient.createEntityManager()) {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<CiIssMasterKeyEntity> query = cb.createQuery(CiIssMasterKeyEntity.class);
            Root<CiIssMasterKeyEntity> root = query.from(CiIssMasterKeyEntity.class);

            Predicate condition = cb.and(
                    cb.equal(root.get("issuerId"), issuerId),
                    cb.equal(root.get("filialId"), filialId),
                    cb.equal(root.get("keyId"), keyId)
            );

            query.where(condition);

            try {
                return em.createQuery(query).getSingleResult();
            } catch (NoResultException e) {
                return null;
            }
        } catch (Exception e) {
            logger.error("Ошибка при поиске мастер-ключа: {}", e.getMessage());
            throw new RuntimeException("Не удалось найти мастер-ключ", e);
        }
    }

    /**
     * Удаляет запись с указанными параметрами
     *
     * @return true, если запись была найдена и удалена
     */
    public boolean delete(Integer issuerId, Integer filialId, Integer keyId) {
        EntityManager em = customDbClient.createEntityManager();
        try {
            em.getTransaction().begin();

            CiIssMasterKeyEntity entity = findByKeys(issuerId, filialId, keyId);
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
            logger.error("Ошибка при удалении мастер-ключа: {}", e.getMessage());
            throw new RuntimeException("Не удалось удалить мастер-ключ", e);
        } finally {
            em.close();
        }
    }
}