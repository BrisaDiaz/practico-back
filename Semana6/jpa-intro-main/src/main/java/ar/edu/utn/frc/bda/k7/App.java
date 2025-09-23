package ar.edu.utn.frc.bda.k7;

import ar.edu.utn.frc.bda.k7.entidades.Film;
import jakarta.persistence.*;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("IntroPU");
                EntityManager em = emf.createEntityManager();) {

            Film f = em.find(Film.class, 25);
            System.out.println(f);
            System.out.println("DAME EL LENGUAJE!!!");
            System.out.println(f.getLanguage());

            var res = em.createQuery(
                "SELECT a FROM Film a", Film.class
                ).getResultList();
            for (var fi : res){
                System.out.println(fi);
            }
        }
    }
}

