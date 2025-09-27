package ar.edu.utn.frc.services;

import java.util.List;
import ar.edu.utn.frc.entities.Genre;
import ar.edu.utn.frc.repositories.GenreRepository;
import jakarta.persistence.EntityManager;


public class GenreService {


    public static Genre findByName(String name, EntityManager em) {
        GenreRepository repository = new GenreRepository(em);
        return repository.findByName(name);
    }

    public static List<Genre> findAll(EntityManager em) {
        GenreRepository repository = new GenreRepository(em);
        return repository.findAll();
    }

    public static void save(Genre genre, EntityManager em) {
        GenreRepository repository = new GenreRepository(em);
        if (GenreService.findByName(genre.getName(), em) == null) {
            repository.save(genre);
        }
    }
}