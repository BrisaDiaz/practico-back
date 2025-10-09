package ar.edu.utn.frc.backend.utils;

import java.awt.GradientPaint;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

import ar.edu.utn.frc.backend.context.ApplicationContext;
import ar.edu.utn.frc.backend.entities.Driver;
import ar.edu.utn.frc.backend.entities.GrandPrix;
import ar.edu.utn.frc.backend.entities.RaceResult;
import ar.edu.utn.frc.backend.entities.Team;
import ar.edu.utn.frc.backend.services.DriverService;
import ar.edu.utn.frc.backend.services.GrandPrixService;
import ar.edu.utn.frc.backend.services.RaceResultService;
import ar.edu.utn.frc.backend.services.TeamService;


public class CsvParser {
    private static final String CSV_SPLIT_REGEX = ",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)";
    private static final String DRIVER_SERVICE_KEY = "driverService";
    private static final String TEAM_SERVICE_KEY = "teamService";
    private static final String GRAND_PRIX_SERVICE_KEY = "grandPrixService";
    private static final String RACE_RESULT_SERVICE_KEY = "raceResultService";
    private static final String FILE_URL = "src/main/resources/files/result.csv";

    public static void parse(ApplicationContext ctx) {
        DriverService driverService = ctx.get(DRIVER_SERVICE_KEY, DriverService.class)
                .orElseThrow(() -> new IllegalStateException(DRIVER_SERVICE_KEY+" no disponible."));
        TeamService teamService = ctx.get(TEAM_SERVICE_KEY, TeamService.class)
                .orElseThrow(() -> new IllegalStateException(TEAM_SERVICE_KEY+" no disponible."));
        GrandPrixService grandPrixService = ctx.get(GRAND_PRIX_SERVICE_KEY, GrandPrixService.class)
                .orElseThrow(() -> new IllegalStateException(GRAND_PRIX_SERVICE_KEY + " no disponible."));
        RaceResultService raceResultService = ctx.get(RACE_RESULT_SERVICE_KEY, RaceResultService.class)
                .orElseThrow(() -> new IllegalStateException(RACE_RESULT_SERVICE_KEY+" no disponible."));

        Path path = Path.of(FILE_URL);
        Map<String, Driver> drivers = new HashMap<>();
        Map<String, Team> teams = new HashMap<>();
        Map<String, GrandPrix> grandPrixs = new HashMap<>();

        try {
            Files.lines(path).limit(2000).skip(1).map(line -> line.split(CSV_SPLIT_REGEX)).forEach(new Consumer<String[]>() {
                @Override
                public void accept(String[] campos) {
                    Driver driver = drivers.get(campos[5]);
                    if (driver == null) {
                        driver = Driver.builder()
                                .id(campos[5])
                                .name(campos[6])
                                .races(new ArrayList<>())
                                .build();
                        
                        drivers.put(campos[5], driver);
                        driverService.save(driver);
                    }
                    
                    Team team = teams.get(campos[7]);
                    if (team == null) {
                        team = Team.builder()
                                .name(campos[7])
                                .races(new ArrayList<>())
                                .build();
                        
                        teams.put(campos[7], team);
                        teamService.save(team);
                    }
                    
                    GrandPrix grandPrix = grandPrixs.get(campos[3]);
                    if (grandPrix == null) {
                        grandPrix = GrandPrix.builder()
                                .name(campos[3])
                                .build();
                        
                        grandPrixs.put(campos[3], grandPrix);
                        grandPrixService.save(grandPrix);
                    }
                    
                    RaceResult raceResult = RaceResult.builder()
                            .id(Integer.parseInt(campos[0]))
                            .season(Integer.parseInt(campos[1]))
                            .round(Integer.parseInt(campos[2]))
                            .grandPrix(grandPrix)
                            .date(LocalDate.parse(campos[4]))
                            .driver(driver)
                            .team(team)
                            .grid(Integer.parseInt(campos[8]))
                            .position(campos[9] != "" ? Integer.parseInt(campos[9]): null)
                            .laps(Integer.parseInt(campos[10]))
                            .timeMs(campos[11] != "" ? Integer.parseInt(campos[11]) : null)
                            .points(Integer.parseInt(campos[12]))
                            .status(campos[13])
                            .build();

                            raceResultService.save(raceResult);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}