package ar.edu.utn.frc.services;

import ar.edu.utn.frc.entities.MediaType;
import ar.edu.utn.frc.repositories.MediaTypeRepository;
import jakarta.persistence.EntityManager;

public class MediaTypeService {

    public static MediaType findByName(String name, EntityManager em) {
        MediaTypeRepository repository = new MediaTypeRepository(em);
        return repository.findByName(name);
    }

    public static void save(MediaType mediaType, EntityManager em) {
        MediaTypeRepository repository = new MediaTypeRepository(em);
        if (MediaTypeService.findByName(mediaType.getName(), em) == null) {
            repository.save(mediaType);
        }
    }
}