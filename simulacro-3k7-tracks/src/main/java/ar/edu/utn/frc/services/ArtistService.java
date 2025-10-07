package ar.edu.utn.frc.services;

import ar.edu.utn.frc.entities.Artist;
import ar.edu.utn.frc.repositories.RepositoryInterface;

public class ArtistService {
    public final RepositoryInterface<Artist> repository;

    public ArtistService(RepositoryInterface<Artist> repository) {
        this.repository = repository;
    }

    public Artist findByName(String name) {
        return repository.findByName(name);
    }

    public void save(Artist artist) {
        repository.save(artist);
    }
}
