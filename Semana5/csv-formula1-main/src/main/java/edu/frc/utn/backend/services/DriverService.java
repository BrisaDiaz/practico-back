package edu.frc.utn.backend.services;

import java.util.List;
import edu.frc.utn.backend.entities.Driver;
import edu.frc.utn.backend.repositories.DriverRepository;
import jakarta.persistence.EntityManager;


public class DriverService {


    public static Driver findById(String id, EntityManager em) {
        DriverRepository repository = new DriverRepository(em);
        return repository.findById(id);
    }

    public static List<Driver> findAll(EntityManager em) {
        DriverRepository repository = new DriverRepository(em);
        return repository.findAll();
    }

    public static void save(Driver driver, EntityManager em) {
        DriverRepository repository = new DriverRepository(em);
        repository.save(driver);
    }
}