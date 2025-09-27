package ar.edu.utn.frc.repositories;

import java.util.List;

import ar.edu.utn.frc.entities.Album;
import jakarta.persistence.EntityManager;


public class AlbumRepository implements RepositoryInterface<Album> {
    private final EntityManager em;

    public AlbumRepository(EntityManager em) {
        this.em = em;
    }

    public void save(Album album) {
        em.getTransaction().begin();
        em.persist(album);
        em.getTransaction().commit();
    }


    public Album findById(Integer id) {
        return em.find(Album.class, id);
    }

    public Album findByName(String name) {
        return em.createQuery("SELECT a FROM Album a WHERE a.name = :name", Album.class)
                .setParameter("name", name)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    public List<Album> findAll() {
        return em.createQuery("SELECT a FROM Album a", Album.class)
                .getResultList();
    }

    public Album update(Album album) {
        em.getTransaction().begin();
        Album updatedAlbum = em.merge(album);
        em.getTransaction().commit();
        return updatedAlbum;
    }

    public void delete(Integer id) {
        em.getTransaction().begin();
        Album album = em.find(Album.class, id);
        if (album != null) {
            em.remove(album);
        }
        em.getTransaction().commit();
    }
}