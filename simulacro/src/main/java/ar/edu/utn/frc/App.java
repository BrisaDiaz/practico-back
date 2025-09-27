package ar.edu.utn.frc;

import java.util.Map;
import java.util.Scanner;

import ar.edu.utn.frc.services.TrackService;
import ar.edu.utn.frc.utils.TxtParser;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;

public class App
{
    private static final Scanner scanner = new Scanner(System.in);
    private static EntityManager em;
    public static void main( String[] args )
    {
        try {

            em = Persistence
            .createEntityManagerFactory("radio")
            .createEntityManager();
            TxtParser.parseTraks(em);
            showMainMenu();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void showMainMenu() {
        Integer option = -1;
        
        while (true) {
            System.out.println("\n----- MENÚ PRINCIPAL -----");
            System.out.println("1. Mostrar cantidad de tracks y duración total");
            System.out.println("2. Generar archivo de tracks por género");
            System.out.println("3. Mostrar lista de álbumes ordenados alfabéticamente");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

       
            try {
                option = scanner.nextInt();
                scanner.nextLine(); 
            } catch (java.util.InputMismatchException e) {
                System.out.println("Error: Ingrese un número válido.");
                scanner.nextLine(); 
                continue; 
            }

            switch (option) {
                case 1:
                    showTrackCountAndDuration();
                    break; 
                case 2:
                    generateGenreTrackFile();
                    break; 
                case 3:
                    showAlbumsOrdered();
                    break; 
                case 0:
                    System.out.println("Saliendo del programa...");
                    em.close();
                    scanner.close();
                    return;
                default:
                    System.out.println("Opción inválida (" + option + "). Intente nuevamente.");
                    break;
            }
        }
    }
    public static void showTrackCountAndDuration(){
        Map<String, Object> results = TrackService.getTrackCountAndDuration(em);
        System.out.println("\n----- INFORME DE TRACKS -----");
        System.out.println("Cantidad total de tracks: " + results.get("totalTracks"));
        System.out.println("Duración total: " + results.get("totalDuration"));
    }

    public static void generateGenreTrackFile() {
        TrackService.generateGenreTrackFile(em);
    }

    public static void showAlbumsOrdered(){
        Map<String, Object> results = TrackService.getAlbumsOrdered(em);
        System.out.println("\n----- LISTA DE ÁLBUMES ORDENADOS ALFABÉTICAMENTE -----");
        results.forEach((albumName, data) -> {
            Map<String, Object> albumData = (Map<String, Object>) data;
            System.out.println("Álbum: " + albumName);
            System.out.println("Cantidad de tracks: " + albumData.get("trackCount"));
            System.out.println("Duración total: " + albumData.get("totalDuration"));
            System.out.println("---------------------------");
        });
    }
}
