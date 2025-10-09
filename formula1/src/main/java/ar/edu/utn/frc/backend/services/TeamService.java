package ar.edu.utn.frc.backend.services;

import java.util.List;

import ar.edu.utn.frc.backend.entities.Team;
import ar.edu.utn.frc.backend.repositories.Repository;

public class TeamService {
        private final Repository<Team, Integer> repository;

        public TeamService(Repository<Team, Integer> repository) {
                this.repository = repository;
        }
        public void save(Team team) {
                repository.save(team);
        }
        public List<Team> getAll(int year) {
        return repository.getByYear(year);
        }
}
