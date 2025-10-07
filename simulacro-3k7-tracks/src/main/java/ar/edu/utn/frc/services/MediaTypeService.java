package ar.edu.utn.frc.services;

import ar.edu.utn.frc.entities.MediaType;
import ar.edu.utn.frc.repositories.RepositoryInterface;

public class MediaTypeService {
    public final RepositoryInterface<MediaType>  repository;

    public MediaTypeService(RepositoryInterface<MediaType> repository) {
        this.repository = repository;
    }

    public MediaType findByName(String name) {
        return repository.findByName(name);
    }

    public void save(MediaType mediaType) {
        repository.save(mediaType);
    }
}
