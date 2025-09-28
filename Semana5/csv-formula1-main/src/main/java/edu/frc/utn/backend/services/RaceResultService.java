package edu.frc.utn.backend.services;

import java.util.List;
import edu.frc.utn.backend.entities.RaceResult;
import edu.frc.utn.backend.repositories.RaceResultRepository;
import jakarta.persistence.EntityManager;


public class RaceResultService {


    public static RaceResult findById(String id, EntityManager em) {
        RaceResultRepository repository = new RaceResultRepository(em);
        return repository.findById(id);
    }

    public static List<RaceResult> findAll(EntityManager em) {
        RaceResultRepository repository = new RaceResultRepository(em);
        return repository.findAll();
    }

    public static List<RaceResult> findByYear(EntityManager em, int year) {
        RaceResultRepository repository = new RaceResultRepository(em);
        return repository.findByYear(year);
    }

    public static void save(RaceResult raceResult, EntityManager em) {
        RaceResultRepository repository = new RaceResultRepository(em);
        repository.save(raceResult);
    }
}