package ar.edu.utn.frc.repositories;

import java.util.List;

import ar.edu.utn.frc.entities.Artist;
import jakarta.persistence.EntityManager;

public class ArtistRepository implements RepositoryInterface<Artist> {
       private final EntityManager em;
    
       public ArtistRepository(EntityManager em) {
           this.em = em;
       }
    
       public void save(Artist artist) {
           em.getTransaction().begin();
           em.persist(artist);
           em.getTransaction().commit();
       }

       public Artist findById(Integer id) {
           return em.find(Artist.class, id);
       }

       public Artist findByName(String name) {
           return em.createQuery("SELECT a FROM Artist a WHERE a.name = :name", Artist.class)
                   .setParameter("name", name)
                   .getResultStream()
                   .findFirst()
                   .orElse(null);
       }

       public List<Artist> findAll() {
           return em.createQuery("SELECT a FROM Artist a", Artist.class)
                   .getResultList();
       }
         
       public Artist update(Artist artist) {
           em.getTransaction().begin();
           Artist updatedArtist = em.merge(artist);
           em.getTransaction().commit();
           return updatedArtist;
       }

       public void delete(Integer id) {
           em.getTransaction().begin();
           Artist artist = em.find(Artist.class, id);
           if (artist != null) {
           em.remove(artist);
           }
           em.getTransaction().commit();
       }
}
