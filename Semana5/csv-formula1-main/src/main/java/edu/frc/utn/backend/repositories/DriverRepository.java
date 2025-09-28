package edu.frc.utn.backend.repositories;

import java.util.List;

import edu.frc.utn.backend.entities.Driver;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class DriverRepository {
    private EntityManager em;

    public DriverRepository(EntityManager em) {
        this.em = em;
    }

    public void save(Driver entity) {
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

    public Driver findById(Object id) {
        return em.find(Driver.class, id);
    }

    public Driver findByName(String name) {
           return em.createQuery("SELECT d FROM Driver d WHERE d.name = :name", Driver.class)
                   .setParameter("name", name)
                   .getResultStream()
                   .findFirst()
                   .orElse(null);
    }

    public List<Driver> findAll() {
        return em.createQuery("SELECT d FROM Driver d", Driver.class)
                .getResultList();
    }
    
    public void delete(Driver entity) {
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

    public Driver update(Driver entity) {
        EntityTransaction transaction = em.getTransaction();
        Driver updatedDriver = null;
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
            return updatedDriver;
        }
    };
}
