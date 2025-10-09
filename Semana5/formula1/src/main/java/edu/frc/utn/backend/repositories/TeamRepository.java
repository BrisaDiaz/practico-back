package edu.frc.utn.backend.repositories;

import java.util.List;

import edu.frc.utn.backend.entities.Team;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class TeamRepository {
    private EntityManager em;

    public TeamRepository(EntityManager em) {
        this.em = em;
    }

    public void save(Team entity) {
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

    public Team findById(Object id) {
        return em.find(Team.class, id);
    }

    public Team findByName(String name) {
           return em.createQuery("SELECT a FROM Team a WHERE a.name = :name", Team.class)
                   .setParameter("name", name)
                   .getResultStream()
                   .findFirst()
                   .orElse(null);
    }

    public List<Team> findAll() {
        return em.createQuery("SELECT e FROM Team e", Team.class)
                .getResultList();
    }
    
    public void delete(Team entity) {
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

    public Team update(Team entity) {
        EntityTransaction transaction = em.getTransaction();
        Team updatedTeam = null;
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
            return updatedTeam;
        }
    };
}
