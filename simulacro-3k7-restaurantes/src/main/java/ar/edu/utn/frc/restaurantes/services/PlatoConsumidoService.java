package ar.edu.utn.frc.restaurantes.services;

import java.util.List;
import ar.edu.utn.frc.restaurantes.entities.PlatoConsumido;
import ar.edu.utn.frc.restaurantes.repositories.RepositoryInterface;

public class PlatoConsumidoService {
        private final RepositoryInterface<PlatoConsumido> repository;

        public PlatoConsumidoService(RepositoryInterface<PlatoConsumido> repository) {
                this.repository = repository;
        }
        public void save(PlatoConsumido platoConsumido) {
                repository.save(platoConsumido);
        }
        public List<PlatoConsumido> findAll() {
        return repository.findAll();
        }
}
