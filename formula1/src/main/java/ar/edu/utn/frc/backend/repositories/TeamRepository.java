package ar.edu.utn.frc.backend.repositories;

import java.util.List;

import ar.edu.utn.frc.backend.entities.Team;

public class TeamRepository extends Repository<Team, Integer> {

    public TeamRepository() {
        super();
    }

    @Override
    public List<Team> getAll() {
        return em.createQuery("SELECT t FROM Team t", Team.class)
                .getResultList();
    }

    @Override
    public List<Team> getByYear(int year) {
        return em.createQuery("SELECT t From Team t " +
                "where FUNCTION('YEAR', t.date) = :year",
                Team.class)
                .setParameter("year", year)
                .getResultList();
    }

    @Override
    public Team getById(Integer id) {
        return em.find(Team.class, id);
    }

}
