package ar.edu.utn.frc.restaurantes.services;

import ar.edu.utn.frc.restaurantes.entities.CategoriaPlatoEnum;
import ar.edu.utn.frc.restaurantes.entities.Cliente;
import ar.edu.utn.frc.restaurantes.entities.PlatoConsumido;
import ar.edu.utn.frc.restaurantes.entities.Sucursal;
import ar.edu.utn.frc.restaurantes.repositories.PlatoConsumidoRepository;
import ar.edu.utn.frc.restaurantes.repositories.RepositoryInterface;
import jakarta.persistence.EntityManager;

public class PlatoConsumidoService {
        private final RepositoryInterface repository;

        public PlatoConsumidoService(RepositoryInterface repository) {
                this.repository = repository;
        }

        public void save(PlatoConsumido platoConsumido) {
                repository.save(platoConsumido);
        }
}
