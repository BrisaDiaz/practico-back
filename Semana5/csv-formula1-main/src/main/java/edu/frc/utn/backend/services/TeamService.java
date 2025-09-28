package edu.frc.utn.backend.services;

import edu.frc.utn.backend.entities.Team;
import edu.frc.utn.backend.repositories.TeamRepository;
import jakarta.persistence.EntityManager;

public class TeamService {

    public static Team findByName(String name, EntityManager em) {
        TeamRepository repository = new TeamRepository(em);

        return repository.findByName(name);
    }

    public static void save(Team team, EntityManager em) {
        TeamRepository repository = new TeamRepository(em);
        repository.save(team);
    }
}
