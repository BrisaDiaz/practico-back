package ar.edu.utn.frc.repositories;

import java.util.List;

import ar.edu.utn.frc.entities.Genre;
import jakarta.persistence.EntityManager;


public class GenreRepository implements RepositoryInterface<Genre> {
    private final EntityManager em;
    
    public GenreRepository(EntityManager em) {
        this.em = em;
    }

     public void save(Genre genre) {
           em.getTransaction().begin();
           em.persist(genre);
           em.getTransaction().commit();
       }

       public Genre findById(Integer id) {
           return em.find(Genre.class, id);
       }

       public Genre findByName(String name) {
           return em.createQuery("SELECT g FROM Genre g WHERE g.name = :name", Genre.class)
                   .setParameter("name", name)
                   .getResultStream()
                   .findFirst()
                   .orElse(null);
       }

       public List<Genre> findAll() {
           return em.createQuery("SELECT g FROM Genre g", Genre.class)
                   .getResultList();
       }
         
       public Genre update(Genre genre) {
           em.getTransaction().begin();
           Genre updatedGenre = em.merge(genre);
           em.getTransaction().commit();
           return updatedGenre;
       }

       public void delete(Integer id) {
           em.getTransaction().begin();
           Genre genre = em.find(Genre.class, id);
           if (genre != null) {
           em.remove(genre);
           }
           em.getTransaction().commit();
       }
}

