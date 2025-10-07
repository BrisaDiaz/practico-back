package ar.edu.utnfrc.backend.repositories;

import java.util.List;

import ar.edu.utnfrc.backend.entities.Puesto;
import jakarta.persistence.EntityManager;

public class PuestoRepository implements RepositoryInterface<Puesto>{
    private final EntityManager em;

    public PuestoRepository(EntityManager em) {
        this.em = em;
    }

    public Puesto save(Puesto puesto) {
        try {
           em.getTransaction().begin();
           em.persist(puesto);
           em.getTransaction().commit();
           return puesto;
       } catch (Exception e) {
           em.getTransaction().rollback();
           throw e;
        }
    }

    public List<Puesto> findAll() {
        return em.createQuery("SELECT p FROM Puesto p", Puesto.class)
                .getResultList();
    }

    public Puesto findById(Integer id) {
        return em.find(Puesto.class, id);
    }

    public Puesto update(Puesto puesto) {
        try {
            em.getTransaction().begin();
            Puesto updatedPuesto = em.merge(puesto);
            em.getTransaction().commit();
            return updatedPuesto;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

    public void delete(Integer id) {
        try {
            em.getTransaction().begin();
            Puesto puesto = em.find(Puesto.class, id);
            if (puesto != null) {
                em.remove(puesto);
            }
        em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

}
