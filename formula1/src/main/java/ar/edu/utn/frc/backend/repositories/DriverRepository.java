package ar.edu.utn.frc.backend.repositories;

import java.util.List;

import ar.edu.utn.frc.backend.entities.Driver;
import jakarta.persistence.EntityManager;

public class DriverRepository extends Repository<Driver, Integer>{

    public DriverRepository() {
        super();
    }

    @Override
    public Driver getById(Integer id) {
        return em.find(Driver.class, id);
    }

    @Override
    public List<Driver> getAll() {
        return em.createQuery("SELECT d FROM Driver d", Driver.class)
                .getResultList();
    }

    @Override
    public List<Driver> getByYear(int year) {
        return em.createQuery("SELECT d From Driver d " +
                "where FUNCTION('YEAR', d.date) = :year",
                Driver.class)
                .setParameter("year", year)
                .getResultList();
    }

}
