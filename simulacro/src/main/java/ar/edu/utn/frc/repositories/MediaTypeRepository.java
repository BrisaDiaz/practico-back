package ar.edu.utn.frc.repositories;

import java.util.List;

import ar.edu.utn.frc.entities.MediaType;
import jakarta.persistence.EntityManager;


public class MediaTypeRepository implements RepositoryInterface<MediaType> {
    private final EntityManager em;

    public MediaTypeRepository(EntityManager em) {
        this.em = em;
    }

    public void save(MediaType mediaType) {
        em.getTransaction().begin();
        em.persist(mediaType);
        em.getTransaction().commit();
    }

    public MediaType findById(Integer id) {
        return em.find(MediaType.class, id);
    }

    public MediaType findByName(String name) {
        return em.createQuery("SELECT m FROM MediaType m WHERE m.name = :name", MediaType.class)
                .setParameter("name", name)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    public List<MediaType> findAll() {
        return em.createQuery("SELECT m FROM MediaType m", MediaType.class)
                .getResultList();
    }

    public MediaType update(MediaType mediaType) {
        em.getTransaction().begin();
        MediaType updatedMediaType = em.merge(mediaType);
        em.getTransaction().commit();
        return updatedMediaType;
    }

    public void delete(Integer id) {
        em.getTransaction().begin();
        MediaType mediaType = em.find(MediaType.class, id);
        if (mediaType != null) {
        em.remove(mediaType);
        }
        em.getTransaction().commit();
    }
}
