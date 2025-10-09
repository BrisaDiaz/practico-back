package ar.edu.utn.frc.backend.services;

import java.util.List;
import ar.edu.utn.frc.backend.entities.GrandPrix;
import ar.edu.utn.frc.backend.repositories.Repository;

public class GrandPrixService {
        private final Repository<GrandPrix, Integer> repository;

        public GrandPrixService(Repository<GrandPrix, Integer> repository) {
                this.repository = repository;
        }
        public void save(GrandPrix grandPrix) {
                repository.save(grandPrix);
        }
        public List<GrandPrix> getAll(int year) {
        return repository.getByYear(year);
        }
}
