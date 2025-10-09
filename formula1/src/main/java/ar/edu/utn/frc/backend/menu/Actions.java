package ar.edu.utn.frc.backend.menu;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

import ar.edu.utn.frc.backend.context.ApplicationContext;
import ar.edu.utn.frc.backend.entities.Driver;
import ar.edu.utn.frc.backend.entities.RaceResult;
import ar.edu.utn.frc.backend.entities.Team;
import ar.edu.utn.frc.backend.services.RaceResultService;
import ar.edu.utn.frc.backend.utils.FileWriter;

public class Actions {
    private static final String RACE_RESULT_SERVICE_KEY = "raceResultService";
    private static final String SCANNER_KEY = "in";
    private static final String REPORTS_FOLDER = "src/main/resources/reports";

    private static int year = 2024;

    public RaceResultService getRaceResultService(ApplicationContext ctx) {
        return ctx.get(RACE_RESULT_SERVICE_KEY, RaceResultService.class)
                .orElseThrow(() -> new IllegalStateException(RACE_RESULT_SERVICE_KEY + " no disponible."));
    }

    public Scanner getScanner(ApplicationContext ctx) {
        return ctx.get(SCANNER_KEY, Scanner.class)
                .orElseThrow(() -> new IllegalStateException("Scanner 'in' no disponible."));
    }

    private void selectYear(ApplicationContext ctx) {
        Scanner scanner = getScanner(ctx);
        System.out.print("Ingrese la temporada (YYYY): ");
        year=scanner.nextInt();
    }


    public void showTop5RaceResultsByPoints(ApplicationContext ctx) {
        selectYear(ctx);
        Map<Driver, Integer> results = getRaceResultService(ctx)
                .getTop5DriversByPoints(year);
        if (results.isEmpty()) {
            System.out.println("No se encontraron datos para esta temporada.");
            return;
        }

        List<String> lines = new ArrayList<>();

        lines.add("rank,driver_id,driver_name,total_points");

        int rank = 1;
        for (Map.Entry<Driver, Integer> entry : results.entrySet()) {
            Driver d = entry.getKey();
            int points = entry.getValue();
            System.out.printf("Rank #%d: Piloto %s (ID: %s) - Puntos: %d\n", rank, d.getName(), d.getId(), points);

            lines.add(String.format("%d,%s,%s,%d", rank, d.getId(), d.getName(), points));
            rank++;
        }

        FileWriter.writeLinesToFile(lines,REPORTS_FOLDER + "/top5_pilotos_" + year + ".csv");
    }

    public void showTopTeamByPoints(ApplicationContext ctx) {
        selectYear(ctx);
        Map.Entry<Team, Integer> result = getRaceResultService(ctx)
                .getTopTeamByPoints(year);
        
        if (result == null) {
            System.out.println("No se encontraron datos para esta temporada.");
            return;
        }

        Team team = result.getKey();
        int points = result.getValue();
        System.out.printf("Escudería: %s (ID: %s) - Puntos Totales: %d\n", team.getName(), team.getId(), points);

        List<String> lines = List.of(
            "team_id,team_name,total_points",
            String.format("%s,%s,%d", team.getId(), team.getName(), points)
        );

        FileWriter.writeLinesToFile(lines,REPORTS_FOLDER + "/escuderias_puntos_" + year + ".csv");
    }

    public void showRaceResultsByWinsAndPodiums(ApplicationContext ctx) {
        selectYear(ctx);
        Map<String, Map.Entry<Driver, Integer>> results = getRaceResultService(ctx)
                .getRaceResultsByWinsAndPodiums(year);

        Map.Entry<Driver, Integer> topWinnerEntry = results.get("winner");
        Map.Entry<Driver, Integer> topPodiumEntry = results.get("podium");
        
        List<String> lines = new ArrayList<>();
        lines.add("metric,driver_id,driver_name,count");
        
        if (topWinnerEntry != null) {
            Driver d = topWinnerEntry.getKey();
            int count = topWinnerEntry.getValue();

            System.out.printf("Métrica 'Victorias': Piloto %s (ID: %s) - Victorias: %d\n", d.getName(), d.getId(),
                    count);
            
            lines.add(String.format("wins,%s,%s,%d", d.getId(), d.getName(), count));
        } else {
            System.out.println("Métrica 'Victorias': No hay datos disponibles.");
        }
        
        if (topPodiumEntry != null) {
            Driver d = topPodiumEntry.getKey();
            int count = topPodiumEntry.getValue();

            System.out.printf("Métrica 'Podios': Piloto %s (ID: %s) - Podios: %d\n", d.getName(), d.getId(),
                    count);
            
            lines.add(String.format("podiums,%s,%s,%d", d.getId(), d.getName(), count));
        } else {
            System.out.println("Métrica 'Podios': No hay datos disponibles.");
        }

        if (topWinnerEntry == null && topPodiumEntry == null) {
            System.out.println("No se encontraron datos para esta temporada.");
            return;
        }

        FileWriter.writeLinesToFile(lines, REPORTS_FOLDER + "/top_victorias_podios_" + year + ".csv");
    }

    public void showDnfRates(ApplicationContext ctx) {
        selectYear(ctx);

        Map<Team, Float> resultsTeams = getRaceResultService(ctx)
                .getTeamsDnfRates(year);
    
        List<String> linesTeams = new ArrayList<>();
        linesTeams.add("team_id,team_name,dnf_rate_percent");

        resultsTeams.entrySet().stream()
            .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
            .forEach(entry -> {
                Team t = entry.getKey();
                Float rate = entry.getValue();
                System.out.printf("Escudería %s (ID: %s) - Tasa DNF: %.2f%%\n", t.getName(), t.getId(), rate);
                linesTeams.add(String.format(Locale.US, "%s,%s,%.2f", t.getId(), t.getName(), rate));
            });
        
        FileWriter.writeLinesToFile(linesTeams, REPORTS_FOLDER + "/dnf_equipos_" + year + ".csv");

        Map.Entry<Driver, Float> resultDriver = getRaceResultService(ctx)
                .getDriverWithLowestDnfRate(year);

        if (resultDriver != null) {
            Driver d = resultDriver.getKey();
            Float rate = resultDriver.getValue();
            System.out.printf("Piloto: %s (ID: %s) - Menor Tasa DNF: %.2f%%\n", d.getName(), d.getId(), rate);

            List<String> linesDriver = List.of(
                "driver_id,driver_name,dnf_rate_percent",
                String.format(Locale.US, "%s,%s,%.2f", d.getId(), d.getName(), rate)
            );

            FileWriter.writeLinesToFile(linesDriver, "./out/dnf_piloto_" + year + ".csv");

        } else {
            System.out.println("No hay pilotos que cumplan con el mínimo de 5 carreras o no hay datos.");
        }

    }

    public void showGrandPrixSpeedComparison(ApplicationContext ctx) {
        selectYear(ctx);
        Map<String, Map.Entry<String, Double>> results = getRaceResultService(ctx)
                .getSlowestAndFastestAverageGrandPrix(year);

        Map.Entry<String, Double> fastest = results.get("fastest");
        Map.Entry<String, Double> slowest = results.get("slowest");

        if (fastest == null || slowest == null) {
             System.out.println("No se encontraron suficientes datos de tiempo para la comparación.");
            return;
        }

        System.out.printf("GP Más RÁPIDO (Menor Avg. Time): %s (Avg: %.3f ms)\n", fastest.getKey(), fastest.getValue());
        System.out.printf("GP Más LENTO (Mayor Avg. Time): %s (Avg: %.3f ms)\n", slowest.getKey(), slowest.getValue());

        List<String> lines = List.of(
            "type,grand_prix,avg_time_ms",
            String.format(Locale.US, "fastest,%s,%.3f", fastest.getKey(), fastest.getValue()),
            String.format(Locale.US, "slowest,%s,%.3f", slowest.getKey(), slowest.getValue())
        );
        
        FileWriter.writeLinesToFile(lines, REPORTS_FOLDER + "/gran_premio_ritmo_" + year + ".csv");
    }
    
    public void showComebackRaceResult(ApplicationContext ctx) {
        selectYear(ctx);
        Map.Entry<Driver, Double> result = getRaceResultService(ctx)
                .getComebackRaceDriver(year);

        if (result == null) {
             System.out.println("No se encontraron datos de pilotos que terminaron carreras.");
            return;
        }

        Driver d = result.getKey();
        Double avgGains = result.getValue();

        System.out.printf("Piloto Remontador: %s (ID: %s) - Promedio posiciones ganadas: %.2f\n",
                d.getName(), d.getId(), avgGains);


        List<String> lines = List.of("driver_id,driver_name,avg_positions_gained",
            String.format(Locale.US, "%s,%s,%.2f", d.getId(), d.getName(), avgGains)
        );

        FileWriter.writeLinesToFile(lines, REPORTS_FOLDER + "/remontadores_" + year + ".csv");
    }
}
