package ar.edu.utn.frc.backend.repositories;

import java.util.List;
import java.util.stream.Stream;

import ar.edu.utn.frc.backend.context.ApplicationContext;
import jakarta.persistence.EntityManager;

public abstract class Repository<T, K> implements RepositoryInterface<T, K>{

    protected EntityManager em;

    public Repository() {
        em = ApplicationContext.getInstance().get("em", EntityManager.class)
                .orElseThrow(() -> new IllegalStateException("EntityManager no disponible."));
    }

    @Override
    public void save(T entity) {
        try {
           em.getTransaction().begin();
           em.persist(entity);
           em.getTransaction().commit();
       } catch (Exception e) {
           em.getTransaction().rollback();
           throw e;
        }
    }

    @Override
    public T update(T entity) {
        try {
            em.getTransaction().begin();
            T updated = em.merge(entity);
            em.getTransaction().commit();
            return updated;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

    @Override
    public T delete(K id) {
         try {
            em.getTransaction().begin();
            T entity = getById(id);
            if (entity != null) {
                em.remove(entity);
                return entity;
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
        return null;
    }

    @Override
    public abstract T getById(K id);

    @Override
    public abstract List<T> getAll();

    @Override
    public abstract List<T> getByYear(int year);

    public abstract Stream<T> getAllStream();
}
