package ar.edu.utn.frc.services;

import ar.edu.utn.frc.entities.Artist;
import ar.edu.utn.frc.repositories.ArtistRepository;
import jakarta.persistence.EntityManager;

public class ArtistService {

    public static Artist findByName(String name, EntityManager em) {
        ArtistRepository repository = new ArtistRepository(em);

        return repository.findByName(name);
    }

    public static void save(Artist artist, EntityManager em) {
        ArtistRepository repository = new ArtistRepository(em);
        if (ArtistService.findByName(artist.getName(), em) == null) {
            repository.save(artist);
        }
    }
}
