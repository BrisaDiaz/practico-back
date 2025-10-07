package ar.edu.utn.frc.restaurantes.repositories;

import java.util.List;

import ar.edu.utn.frc.restaurantes.entities.Cliente;
import jakarta.persistence.EntityManager;

public class ClienteRepository implements RepositoryInterface<Cliente>{
    private final EntityManager em;

    public ClienteRepository(EntityManager em) {
        this.em = em;
    }

    public void save(Cliente cliente) {
        try {
           em.getTransaction().begin();
           em.persist(cliente);
           em.getTransaction().commit();
       } catch (Exception e) {
           em.getTransaction().rollback();
           throw e;
        }
    }

    public Cliente findByDni(String dni) {
        return em.createQuery("SELECT c FROM Cliente c WHERE c.dni = :dni", Cliente.class)
                .setParameter("dni", dni)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    public List<Cliente> findAll() {
        return em.createQuery("SELECT c FROM Cliente c", Cliente.class)
                .getResultList();
    }

    public Cliente findById(Integer id) {
        return em.find(Cliente.class, id);
    }

    public Cliente update(Cliente cliente) {
        try {
            em.getTransaction().begin();
            Cliente updatedCliente = em.merge(cliente);
            em.getTransaction().commit();
            return updatedCliente;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

    public void delete(Integer id) {
        try {
            em.getTransaction().begin();
            Cliente cliente = em.find(Cliente.class, id);
            if (cliente != null) {
                em.remove(cliente);
            }
        em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

}
