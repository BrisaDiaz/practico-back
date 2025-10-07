package ar.edu.utn.frc.restaurantes.repositories;

import java.util.List;

import ar.edu.utn.frc.restaurantes.entities.Sucursal;
import ar.edu.utn.frc.restaurantes.entities.Sucursal;
import ar.edu.utn.frc.restaurantes.entities.Sucursal;
import jakarta.persistence.EntityManager;

public class SucursalRepository implements RepositoryInterface<Sucursal>{
    private final EntityManager em;
    
    public SucursalRepository(EntityManager em) {
        this.em = em;
    }

    public void save(Sucursal sucursal) {
        try {
            em.getTransaction().begin();
            em.persist(sucursal);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

    public Sucursal findByName(String nombre) {
        return em.createQuery("SELECT s FROM Sucursal s WHERE s.nombre = :nombre", Sucursal.class)
                .setParameter("nombre", nombre)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    public Sucursal findById(Integer id) {
        return em.find(Sucursal.class, id);
    }

    public List<Sucursal> findAll() {
        return em.createQuery("SELECT s FROM Sucursal s", Sucursal.class)
                .getResultList();
    }

    public Sucursal update(Sucursal sucursal) {
        try {
            em.getTransaction().begin();
            Sucursal updatedSucursal = em.merge(sucursal);
            em.getTransaction().commit();
            return updatedSucursal;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

    public void delete(Integer id) {
        try {
            em.getTransaction().begin();
            Sucursal sucursal = em.find(Sucursal.class, id);
            if (sucursal != null) {
                em.remove(sucursal);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

}
