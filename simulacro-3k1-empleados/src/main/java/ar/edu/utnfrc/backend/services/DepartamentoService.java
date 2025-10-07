package ar.edu.utnfrc.backend.services;

import java.util.List;
import ar.edu.utnfrc.backend.entities.Departamento;
import ar.edu.utnfrc.backend.repositories.RepositoryInterface;

public class DepartamentoService {
    private final RepositoryInterface repository;

    public DepartamentoService(RepositoryInterface repository) {
        this.repository = repository;
    }

    public Departamento save(Departamento departamento) {
        return (Departamento) repository.save(departamento);
    }

    public List<Departamento> findAll() {
        return repository.findAll();
    }
}
