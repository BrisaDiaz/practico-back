package ar.edu.utn.frc.backend.repositories;

import java.util.List;

import ar.edu.utn.frc.backend.entities.RaceResult;

public class RaceResultRepository extends Repository<RaceResult, Integer>{

    public RaceResultRepository() {
        super();
    }

    @Override
    public List<RaceResult> getAll() {
        return em.createQuery("SELECT r FROM RaceResult r", RaceResult.class)
                .getResultList();
    }

    @Override
    public List<RaceResult> getByYear(int year) {
        return em.createQuery("SELECT r From RaceResult r " +
                "where FUNCTION('YEAR', r.date) = :year",
                RaceResult.class)
                .setParameter("year", year)
                .getResultList();
    }

    @Override
    public RaceResult getById(Integer id) {
        return em.find(RaceResult.class, id);
    }

}
