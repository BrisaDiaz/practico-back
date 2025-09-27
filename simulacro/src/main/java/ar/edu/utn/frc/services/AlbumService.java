package ar.edu.utn.frc.services;

import java.util.List;

import ar.edu.utn.frc.entities.Album;
import ar.edu.utn.frc.repositories.AlbumRepository;
import jakarta.persistence.EntityManager;

public class AlbumService {


    public static Album findByName(String name, EntityManager em) {
        AlbumRepository repository = new AlbumRepository(em);
        return repository.findByName(name);
    }

    public static List<Album> findAll(EntityManager em) {
        AlbumRepository repository = new AlbumRepository(em);
        return repository.findAll();
    }

    public static void save(Album album, EntityManager em) {
        AlbumRepository repository = new AlbumRepository(em);
        if (AlbumService.findByName(album.getName(), em) == null) {
            repository.save(album);
        }
    }
}