package ar.edu.utn.frc.backend.repositories;

import java.util.List;

import ar.edu.utn.frc.backend.entities.GrandPrix;

public class GrandPrixRepository extends Repository<GrandPrix, Integer>{
    public GrandPrixRepository() {
        super();
    }

    @Override
    public List<GrandPrix> getAll() {
        return em.createQuery("SELECT g FROM GrandPrix g", GrandPrix.class)
                .getResultList();
    }

    @Override
    public List<GrandPrix> getByYear(int year) {
        return em.createQuery("SELECT g From GrandPrix g " +
                "where FUNCTION('YEAR', g.date) = :year",
                GrandPrix.class)
                .setParameter("year", year)
                .getResultList();
    }

    @Override
    public GrandPrix getById(Integer id) {
        return em.find(GrandPrix.class, id);
    }

}
