package edu.frc.utn.backend.repositories;

import java.util.List;

import edu.frc.utn.backend.entities.GrandPrix;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class GrandPrixRepository {
    private EntityManager em;

    public GrandPrixRepository(EntityManager em) {
        this.em = em;
    }

    public void save(GrandPrix entity) {
        EntityTransaction transaction = em.getTransaction();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();

            if (transaction.isActive()) {
                transaction.rollback();
            }
        }
    }

    public GrandPrix findById(Object id) {
        return em.find(GrandPrix.class, id);
    }

    public GrandPrix findByName(String name) {
           return em.createQuery("SELECT g FROM GrandPrix g WHERE g.name = :name", GrandPrix.class)
                   .setParameter("name", name)
                   .getResultStream()
                   .findFirst()
                   .orElse(null);
    }

    public List<GrandPrix> findAll() {
        return em.createQuery("SELECT g FROM GrandPrix g", GrandPrix.class)
                .getResultList();
    }
    
    public void delete(GrandPrix entity) {
        EntityTransaction transaction = em.getTransaction();
        try {
            em.getTransaction().begin();
            em.remove(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();

            if (transaction.isActive()) {
                transaction.rollback();
            }
        }
    };

    public GrandPrix update(GrandPrix entity) {
        EntityTransaction transaction = em.getTransaction();
        GrandPrix updatedGrandPrix = null;
        try {
            em.getTransaction().begin();
            em.merge(entity);
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();

            if (transaction.isActive()) {
                transaction.rollback();
            }
        } finally {
            return updatedGrandPrix;
        }
    };
}
