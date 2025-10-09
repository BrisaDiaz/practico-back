package edu.frc.utn.backend;

import edu.frc.utn.backend.services.F1StatsService;
import edu.frc.utn.backend.util.CsvParser;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import edu.frc.utn.backend.entities.Driver;
import edu.frc.utn.backend.util.FileWriter;

public class MenuApp 
{
    private static final Scanner scanner = new Scanner(System.in);
    private static EntityManager em;

    public static void main(String[] args) {
        try {
            
            em = Persistence
            .createEntityManagerFactory("formula1")
            .createEntityManager();

            CsvParser.parseRaceResults(em);
            showMainMenu();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    
    private static void showMainMenu() {
    int option;
        do {
            System.out.println("\n=== Menú de Reportes de Temporada ===");
            System.out.println("1. Top 5 Pilotos con Más Puntos");
            System.out.println("2. Escudería con Más Puntos Acumulados");
            System.out.println("3. Piloto con Más Victorias y Piloto con Más Podios");
            System.out.println("4. Tasa de DNF por Escudería y Piloto con Menor Tasa de DNF");
            System.out.println("5. Gran Premio Más 'Lento' y Más 'Rápido' (Tiempo Promedio)");
            System.out.println("6. Piloto 'Remontador' (Mayor Promedio de Posiciones Ganadas)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            option = scanner.nextInt();

            try {
                Integer selectedYear = (option != 0) ? selectYear() : null;

                switch (option) {
                    case 1 -> showTop5DriversByPoints(selectedYear);
                    case 2 -> showTopTeamByPoints(selectedYear);
                    case 3 -> showDriversByWinsAndPodiums(selectedYear);
                    case 4 -> showDnfRates(selectedYear);
                    case 5 -> showGrandPrixSpeedComparison(selectedYear);
                    case 6 -> showComebackDriver(selectedYear);
                    case 0 -> cleanup();
                    default -> System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
                scanner.nextLine();
                cleanup();
                option = -1;
            }

        } while (option != 0);
    }

    private static int selectYear() {
        System.out.print("Ingrese la temporada (YYYY): ");
        return scanner.nextInt();
    }

    private static void cleanup() {
        em.close();
        scanner.close();
    }

    private static void showTop5DriversByPoints(Integer year) {
        String FILE_PATH = String.format("src/main/resources/files/top5_drivers_%d.csv", year);
        List<Map<String, Object>> results = F1StatsService.getTop5DriversByPoints(em, year);
        System.out.println("===========TOP 5 PILOTOS CON MÁS PUNTOS===========");
        for (int i = 1; i <= results.size(); i++) {
            Driver driver = (Driver) results.get(i).get("driver");
            Integer totalPoints = (Integer) results.get(i).get("totalPoints");
            System.out.format("Piloto: %s (ID: %d) | Puntos totales: %d",
                    driver.getName(), driver.getId(), totalPoints);
        }
        // 3. Transformación de los datos a una lista de líneas CSV (Strings)
        List<String> csvLines = Stream.concat(
                    Stream.of("driver_id,driver_name,total_points"), // Encabezado
                    results.stream().map(entry ->
                        {
                            Driver driver = (Driver) entry.get("driver");
                            Integer totalPoints = (Integer) entry.get("totalPoints");
                            return String.format("%s,%s,%d", driver.getId(), driver.getName(), totalPoints);
                        })
                    ).collect(Collectors.toList());

        // --- Lógica de I/O: Delegada al método genérico ---
        FileWriter.writeLinesToFile(csvLines, FILE_PATH);
    }

    private static void showTopTeamByPoints(Integer year) {
        System.out.println("Reporte: Escudería con Más Puntos Acumulados en la temporada " + year);
        // Lógica para obtener la escudería con más puntos...
    }

    private static void showDriversByWinsAndPodiums(Integer year) {
        System.out.println("Reporte: Piloto con Más Victorias y Más Podios en la temporada " + year);
        // Lógica para obtener piloto con más victorias (position=1) y más podios (position<=3)...
    }

    private static void showDnfRates(Integer year) {
        System.out.println("Reporte: Tasa de DNF por Escudería y Piloto con Menor Tasa de DNF en la temporada " + year);
        // Lógica para obtener la tasa de DNF por escudería y el piloto con menor tasa de DNF (min 5 carreras)...
    }

    private static void showGrandPrixSpeedComparison(Integer year) {
        System.out.println("Reporte: Gran Premio Más 'Lento' y Más 'Rápido' en la temporada " + year);
        // Lógica para obtener GP más lento (mayor time_ms promedio) y más rápido (menor time_ms promedio)...
    }

    private static void showComebackDriver(Integer year) {
        System.out.println("Reporte: Piloto 'Remontador' (Mayor Promedio de Posiciones Ganadas) en la temporada " + year);
        // Lógica para obtener el piloto con mayor promedio de posiciones ganadas (grid - position)...
    }

}
