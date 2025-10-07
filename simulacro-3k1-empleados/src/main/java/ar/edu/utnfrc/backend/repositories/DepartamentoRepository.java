package ar.edu.utnfrc.backend.repositories;

import java.util.List;

import ar.edu.utnfrc.backend.entities.Departamento;
import jakarta.persistence.EntityManager;

public class DepartamentoRepository implements RepositoryInterface<Departamento>{
    private final EntityManager em;

    public DepartamentoRepository(EntityManager em) {
        this.em = em;
    }

    public Departamento save(Departamento departamento) {
        try {
           em.getTransaction().begin();
           em.persist(departamento);
           em.getTransaction().commit();
           return departamento;
       } catch (Exception e) {
           em.getTransaction().rollback();
           throw e;
        }
    }

    public List<Departamento> findAll() {
        return em.createQuery("SELECT d FROM Departamento d", Departamento.class)
                .getResultList();
    }

    public Departamento findById(Integer id) {
        return em.find(Departamento.class, id);
    }

    public Departamento update(Departamento departamento) {
        try {
            em.getTransaction().begin();
            Departamento updatedDepartamento = em.merge(departamento);
            em.getTransaction().commit();
            return updatedDepartamento;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

    public void delete(Integer id) {
        try {
            em.getTransaction().begin();
            Departamento departamento = em.find(Departamento.class, id);
            if (departamento != null) {
                em.remove(departamento);
            }
        em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

}
