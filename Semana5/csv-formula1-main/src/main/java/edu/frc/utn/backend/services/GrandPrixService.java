package edu.frc.utn.backend.services;

import edu.frc.utn.backend.entities.GrandPrix;
import edu.frc.utn.backend.repositories.GrandPrixRepository;
import jakarta.persistence.EntityManager;

public class GrandPrixService {

    public static GrandPrix findByName(String name, EntityManager em) {
        GrandPrixRepository repository = new GrandPrixRepository(em);

        return repository.findByName(name);
    }

    public static void save(GrandPrix grandPrix, EntityManager em) {
        GrandPrixRepository repository = new GrandPrixRepository(em);
        repository.save(grandPrix);
    }
}
