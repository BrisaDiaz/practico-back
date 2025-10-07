package ar.edu.utn.frc.services;

import ar.edu.utn.frc.entities.Composer;
import ar.edu.utn.frc.repositories.RepositoryInterface;

public class ComposerService {
    public final RepositoryInterface repository;

    public ComposerService(RepositoryInterface repository) {
        this.repository = repository;
    }

    public Composer findByName(String name) {
        return (Composer) repository.findByName(name);
    }

    public void save(Composer composer) {
        repository.save(composer);
    }
}
