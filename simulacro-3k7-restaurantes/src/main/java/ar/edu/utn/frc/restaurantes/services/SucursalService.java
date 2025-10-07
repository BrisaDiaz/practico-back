package ar.edu.utn.frc.restaurantes.services;

import java.util.ArrayList;

import ar.edu.utn.frc.restaurantes.entities.Sucursal;
import ar.edu.utn.frc.restaurantes.repositories.RepositoryInterface;
import ar.edu.utn.frc.restaurantes.repositories.SucursalRepository;
import jakarta.persistence.EntityManager;

public class SucursalService {
    private final RepositoryInterface repository;

    public SucursalService(RepositoryInterface repository) {
        this.repository = repository;
    }

    public void save(Sucursal sucursal) {
        repository.save(sucursal);
    }
}
