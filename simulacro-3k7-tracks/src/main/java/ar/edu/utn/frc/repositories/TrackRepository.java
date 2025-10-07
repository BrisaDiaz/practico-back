package ar.edu.utn.frc.repositories;

import java.util.List;

import ar.edu.utn.frc.entities.Track;
import jakarta.persistence.EntityManager;

public class TrackRepository implements RepositoryInterface<Track> {
    private final EntityManager em;
    
    public TrackRepository(EntityManager em) {
        this.em = em;
    }

    public void save(Track track) {
        em.getTransaction().begin();
        em.persist(track);
        em.getTransaction().commit();
    }

    public Track findById(Integer id) {
        return em.find(Track.class, id);
    }

    public Track findByName(String name) {
        return em.createQuery("SELECT t FROM Track t WHERE t.name = :name", Track.class)
                .setParameter("name", name)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    public List<Track> findAll() {
        return em.createQuery("SELECT t FROM Track t", Track.class)
                .getResultList();
    }

    public Track update(Track track) {
        em.getTransaction().begin();
        Track updatedTrack = em.merge(track);
        em.getTransaction().commit();
        return updatedTrack;
    }

    public void delete(Integer id) {
        em.getTransaction().begin();
        Track track = em.find(Track.class, id);
        if (track != null) {
        em.remove(track);
        }
        em.getTransaction().commit();
    }
}
