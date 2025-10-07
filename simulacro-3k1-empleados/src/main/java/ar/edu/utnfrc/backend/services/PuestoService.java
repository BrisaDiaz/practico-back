package ar.edu.utnfrc.backend.services;

import java.util.List;
import ar.edu.utnfrc.backend.entities.Puesto;
import ar.edu.utnfrc.backend.repositories.RepositoryInterface;

public class PuestoService {
    private final RepositoryInterface repository;

    public PuestoService(RepositoryInterface repository) {
        this.repository = repository;
    }

    public Puesto save(Puesto puesto) {
        return (Puesto) repository.save(puesto);
    }

    public List<Puesto> findAll() {
        return repository.findAll();
    }
}
