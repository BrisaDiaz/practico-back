package ar.edu.utn.frc.repositories;

import java.util.List;

import ar.edu.utn.frc.entities.Composer;
import jakarta.persistence.EntityManager;


public class ComposerRepository implements RepositoryInterface<Composer> {
    private final EntityManager em;
    
    public ComposerRepository(EntityManager em) {
        this.em = em;
    }
    
    public void save(Composer composer) {
           em.getTransaction().begin();
           em.persist(composer);
           em.getTransaction().commit();
       }

       public Composer findById(Integer id) {
           return em.find(Composer.class, id);
       }

       public Composer findByName(String name) {
           return em.createQuery("SELECT c FROM Composer c WHERE c.name = :name", Composer.class)
                   .setParameter("name", name)
                   .getResultStream()
                   .findFirst()
                   .orElse(null);
       }

       public List<Composer> findAll() {
           return em.createQuery("SELECT c FROM Composer c", Composer.class)
                   .getResultList();
       }
         
       public Composer update(Composer composer) {
           em.getTransaction().begin();
           Composer updatedComposer = em.merge(composer);
           em.getTransaction().commit();
           return updatedComposer;
       }

       public void delete(Integer id) {
           em.getTransaction().begin();
           Composer composer = em.find(Composer.class, id);
           if (composer != null) {
           em.remove(composer);
           }
           em.getTransaction().commit();
       }
}