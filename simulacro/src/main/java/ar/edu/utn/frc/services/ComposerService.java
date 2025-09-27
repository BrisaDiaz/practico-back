package ar.edu.utn.frc.services;

import ar.edu.utn.frc.entities.Composer;
import ar.edu.utn.frc.repositories.ComposerRepository;
import jakarta.persistence.EntityManager;

public class ComposerService {

    public static Composer findByName(String name, EntityManager em) {
        ComposerRepository repository = new ComposerRepository(em);
        return repository.findByName(name);
    }

    public static void save(Composer composer, EntityManager em) {
        ComposerRepository repository = new ComposerRepository(em);
        if (ComposerService.findByName(composer.getName(), em) == null) {
            repository.save(composer);
        }
    }
}
