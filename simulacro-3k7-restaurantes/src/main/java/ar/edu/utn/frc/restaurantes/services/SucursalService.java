package ar.edu.utn.frc.restaurantes.services;

import ar.edu.utn.frc.restaurantes.entities.Sucursal;
import ar.edu.utn.frc.restaurantes.repositories.RepositoryInterface;

public class SucursalService {
    private final RepositoryInterface repository;

    public SucursalService(RepositoryInterface repository) {
        this.repository = repository;
    }

    public void save(Sucursal sucursal) {
        repository.save(sucursal);
    }
}
