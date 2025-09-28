package edu.frc.utn.backend.repositories;

import java.util.List;

import edu.frc.utn.backend.entities.RaceResult;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.criteria.Order;

public class RaceResultRepository {
    private EntityManager em;

    public RaceResultRepository(EntityManager em) {
        this.em = em;
    }

    public void save(RaceResult entity) {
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

    public RaceResult findById(Object id) {
        return em.find(RaceResult.class, id);
    }

    public List<RaceResult> findAll() {
        return em.createQuery("SELECT r FROM RaceResult r", RaceResult.class)
                .getResultList();
    }
    
    public List<RaceResult> findByYear(int year) {
        return em.createQuery("SELECT r From RaceResult r " +
                "where FUNCTION('YEAR', o.date) = :year",
                RaceResult.class)
                .setParameter("year", year)
                .getResultList();
    }
    public void delete(RaceResult entity) {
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

    public RaceResult update(RaceResult entity) {
        EntityTransaction transaction = em.getTransaction();
        RaceResult updatedRaceResult = null;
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
            return updatedRaceResult;
        }
    };
}
