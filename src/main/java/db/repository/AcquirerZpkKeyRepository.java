package db.repository;

import db.client.CustomDbClient;
import db.entity.AcquirerZpkKeyEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class AcquirerZpkKeyRepository {

    private static final Logger logger = LoggerFactory.getLogger(AcquirerZpkKeyRepository.class);
    private final CustomDbClient customDbClient;

    public AcquirerZpkKeyRepository(CustomDbClient customDbClient) {
        this.customDbClient = customDbClient;
    }

    /**
     * Проверяет существование записи по ID эмитента
     */
    public boolean existsByIssuerId(Integer issuerId) {
        try (EntityManager em = customDbClient.createEntityManager()) {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Long> query = cb.createQuery(Long.class);
            Root<AcquirerZpkKeyEntity> root = query.from(AcquirerZpkKeyEntity.class);

            Predicate condition = cb.equal(root.get("issuerId"), issuerId);

            query.select(cb.count(root)).where(condition);

            Long count = em.createQuery(query).getSingleResult();
            return count > 0;
        } catch (Exception e) {
            logger.error("Ошибка при проверке существования ZPK ключа для эмитента: {}", e.getMessage());
            throw new RuntimeException("Не удалось проверить существование ZPK ключа для эмитента", e);
        }
    }

    /**
     * Сохраняет новую запись в базу данных
     */
    public void save(AcquirerZpkKeyEntity entity) {
        EntityManager em = customDbClient.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            logger.error("Ошибка при сохранении ZPK ключа для эмитента: {}", e.getMessage());
            throw new RuntimeException("Не удалось сохранить ZPK ключ для эмитента", e);
        } finally {
            em.close();
        }
    }

    /**
     * Обновляет существующую запись в базе данных
     */
    public void update(AcquirerZpkKeyEntity entity) {
        EntityManager em = customDbClient.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            logger.error("Ошибка при обновлении ZPK ключа для эмитента: {}", e.getMessage());
            throw new RuntimeException("Не удалось обновить ZPK ключ для эмитента", e);
        } finally {
            em.close();
        }
    }

    /**
     * Находит запись по ID эмитента
     *
     * @return найденную сущность или null, если запись не найдена
     */
    public AcquirerZpkKeyEntity findByIssuerId(Integer issuerId) {
        try (EntityManager em = customDbClient.createEntityManager()) {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<AcquirerZpkKeyEntity> query = cb.createQuery(AcquirerZpkKeyEntity.class);
            Root<AcquirerZpkKeyEntity> root = query.from(AcquirerZpkKeyEntity.class);

            Predicate condition = cb.equal(root.get("issuerId"), issuerId);

            query.where(condition);

            try {
                return em.createQuery(query).getSingleResult();
            } catch (NoResultException e) {
                return null;
            }
        } catch (Exception e) {
            logger.error("Ошибка при поиске ZPK ключа для эмитента: {}", e.getMessage());
            throw new RuntimeException("Не удалось найти ZPK ключ для эмитента", e);
        }
    }

    /**
     * Находит все активные ключи (срок действия которых не истек)
     */
    public List<AcquirerZpkKeyEntity> findAllActive() {
        try (EntityManager em = customDbClient.createEntityManager()) {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<AcquirerZpkKeyEntity> query = cb.createQuery(AcquirerZpkKeyEntity.class);
            Root<AcquirerZpkKeyEntity> root = query.from(AcquirerZpkKeyEntity.class);

            Predicate condition = cb.greaterThanOrEqualTo(root.get("expirationDateTime"), 
                                                        java.time.LocalDateTime.now());

            query.where(condition);

            return em.createQuery(query).getResultList();
        } catch (Exception e) {
            logger.error("Ошибка при поиске активных ZPK ключей: {}", e.getMessage());
            throw new RuntimeException("Не удалось найти активные ZPK ключи", e);
        }
    }

    /**
     * Удаляет запись по ID эмитента
     *
     * @return true, если запись была найдена и удалена
     */
    public boolean deleteByIssuerId(Integer issuerId) {
        EntityManager em = customDbClient.createEntityManager();
        try {
            em.getTransaction().begin();

            AcquirerZpkKeyEntity entity = findByIssuerId(issuerId);
            if (entity == null) {
                em.getTransaction().rollback();
                return false;
            }

            em.remove(em.contains(entity) ? entity : em.merge(entity));
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            logger.error("Ошибка при удалении ZPK ключа для эмитента: {}", e.getMessage());
            throw new RuntimeException("Не удалось удалить ZPK ключ для эмитента", e);
        } finally {
            em.close();
        }
    }
}