package ar.edu.utn.frc.restaurantes.repositories;

import java.util.List;

import ar.edu.utn.frc.restaurantes.entities.PlatoConsumido;
import ar.edu.utn.frc.restaurantes.entities.PlatoConsumido;
import jakarta.persistence.EntityManager;

public class PlatoConsumidoRepository implements RepositoryInterface<PlatoConsumido>{
    private final EntityManager em;
    
    public PlatoConsumidoRepository(EntityManager em) {
        this.em = em;
    }

    public void save(PlatoConsumido consumo) {
        try {
            em.getTransaction().begin();
            em.persist(consumo);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

    public PlatoConsumido findById(Integer id) {
        return em.find(PlatoConsumido.class, id);
    }

    public List<PlatoConsumido> findAll() {
        return em.createQuery("SELECT p FROM PlatoConsumido p", PlatoConsumido.class)
                .getResultList();
    }


    public PlatoConsumido update(PlatoConsumido consumo) {
        try {
            em.getTransaction().begin();
            PlatoConsumido updatedPlatoConsumido = em.merge(consumo);
            em.getTransaction().commit();
            return updatedPlatoConsumido;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

    public void delete(Integer id) {
        try {
            em.getTransaction().begin();
            PlatoConsumido consumo = em.find(PlatoConsumido.class, id);
            if (consumo != null) {
                em.remove(consumo);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

}
