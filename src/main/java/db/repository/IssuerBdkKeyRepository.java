package db.repository;

import db.client.CustomDbClient;
import db.entity.IssuerBdkKeyEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IssuerBdkKeyRepository {

    private static final Logger logger = LoggerFactory.getLogger(IssuerBdkKeyRepository.class);
    private final CustomDbClient customDbClient;

    public IssuerBdkKeyRepository(CustomDbClient customDbClient) {
        this.customDbClient = customDbClient;
    }

    /**
     * Проверяет существование записи по ID эквайера
     */
    public boolean existsByAcquirerId(Integer acquirerId) {
        try (EntityManager em = customDbClient.createEntityManager()) {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<Long> query = cb.createQuery(Long.class);
            Root<IssuerBdkKeyEntity> root = query.from(IssuerBdkKeyEntity.class);

            Predicate condition = cb.equal(root.get("acquirerId"), acquirerId);

            query.select(cb.count(root)).where(condition);

            Long count = em.createQuery(query).getSingleResult();
            return count > 0;
        } catch (Exception e) {
            logger.error("Ошибка при проверке существования BDK ключа для эквайера: {}", e.getMessage());
            throw new RuntimeException("Не удалось проверить существование BDK ключа для эквайера", e);
        }
    }

    /**
     * Сохраняет новую запись в базу данных
     */
    public void save(IssuerBdkKeyEntity entity) {
        EntityManager em = customDbClient.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            logger.error("Ошибка при сохранении BDK ключа для эквайера: {}", e.getMessage());
            throw new RuntimeException("Не удалось сохранить BDK ключ для эквайера", e);
        } finally {
            em.close();
        }
    }

    /**
     * Находит запись по ID эквайера
     *
     * @return найденную сущность или null, если запись не найдена
     */
    public IssuerBdkKeyEntity findByAcquirerId(Integer acquirerId) {
        try (EntityManager em = customDbClient.createEntityManager()) {
            CriteriaBuilder cb = em.getCriteriaBuilder();
            CriteriaQuery<IssuerBdkKeyEntity> query = cb.createQuery(IssuerBdkKeyEntity.class);
            Root<IssuerBdkKeyEntity> root = query.from(IssuerBdkKeyEntity.class);

            Predicate condition = cb.equal(root.get("acquirerId"), acquirerId);

            query.where(condition);

            try {
                return em.createQuery(query).getSingleResult();
            } catch (NoResultException e) {
                return null;
            }
        } catch (Exception e) {
            logger.error("Ошибка при поиске BDK ключа для эквайера: {}", e.getMessage());
            throw new RuntimeException("Не удалось найти BDK ключ для эквайера", e);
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

            IssuerBdkKeyEntity entity = findByAcquirerId(acquirerId);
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
            logger.error("Ошибка при удалении BDK ключа для эквайера: {}", e.getMessage());
            throw new RuntimeException("Не удалось удалить BDK ключ для эквайера", e);
        } finally {
            em.close();
        }
    }
}