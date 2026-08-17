package db.repository;

import db.client.CustomDbClient;
import db.entity.IssuerZpkKeyEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IssuerZpkKeyRepository {

    private static final Logger logger = LoggerFactory.getLogger(IssuerZpkKeyRepository.class);
    private final CustomDbClient customDbClient;

    public IssuerZpkKeyRepository(CustomDbClient customDbClient) {
        this.customDbClient = customDbClient;
    }

    /**
     * Проверяет существование записи по ID эквайера
     */
    public boolean existsByAcquirerId(Integer acquirerId) {
        try (EntityManager em = customDbClient.createEntityManager()) {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Long> query = cb.createQuery(Long.class);
            Root<IssuerZpkKeyEntity> root = query.from(IssuerZpkKeyEntity.class);

            Predicate condition = cb.equal(root.get("acquirerId"), acquirerId);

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
    public void save(IssuerZpkKeyEntity entity) {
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
     * Находит запись по ID эквайера
     *
     * @return найденную сущность или null, если запись не найдена
     */
    public IssuerZpkKeyEntity findByAcquirerId(Integer acquirerId) {
        try (EntityManager em = customDbClient.createEntityManager()) {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<IssuerZpkKeyEntity> query = cb.createQuery(IssuerZpkKeyEntity.class);
            Root<IssuerZpkKeyEntity> root = query.from(IssuerZpkKeyEntity.class);

            Predicate condition = cb.equal(root.get("acquirerId"), acquirerId);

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
     * Удаляет запись по ID эквайера
     *
     * @return true, если запись была найдена и удалена
     */
    public boolean deleteByAcquirerId(Integer acquirerId) {
        EntityManager em = customDbClient.createEntityManager();
        try {
            em.getTransaction().begin();

            IssuerZpkKeyEntity entity = findByAcquirerId(acquirerId);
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