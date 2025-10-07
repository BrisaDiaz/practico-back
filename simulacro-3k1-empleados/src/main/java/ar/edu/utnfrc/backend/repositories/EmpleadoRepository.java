package ar.edu.utnfrc.backend.repositories;

import java.util.List;

import ar.edu.utnfrc.backend.entities.Empleado;
import jakarta.persistence.EntityManager;

public class EmpleadoRepository implements RepositoryInterface<Empleado>{
    private final EntityManager em;

    public EmpleadoRepository(EntityManager em) {
        this.em = em;
    }

    public Empleado save(Empleado empleado) {
        try {
            em.getTransaction().begin();
            em.persist(empleado);
            em.getTransaction().commit();
            return empleado;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }


    public List<Empleado> findAll() {
        return em.createQuery("SELECT e FROM Empleado e", Empleado.class)
                .getResultList();
    }

    public Empleado findById(Integer id) {
        return em.find(Empleado.class, id);
    }

    public Empleado update(Empleado empleado) {
        try {
            em.getTransaction().begin();
            Empleado updatedEmpleado = em.merge(empleado);
            em.getTransaction().commit();
            return updatedEmpleado;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

    public void delete(Integer id) {
        try {
            em.getTransaction().begin();
            Empleado empleado = em.find(Empleado.class, id);
            if (empleado != null) {
                em.remove(empleado);
            }
        em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        }
    }

}
