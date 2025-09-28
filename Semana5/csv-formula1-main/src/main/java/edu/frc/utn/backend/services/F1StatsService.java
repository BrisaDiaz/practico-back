package edu.frc.utn.backend.services;

import jakarta.persistence.EntityManager;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.Locale;
import java.util.ArrayList;

import edu.frc.utn.backend.entities.Driver;
import edu.frc.utn.backend.entities.RaceResult;
import edu.frc.utn.backend.entities.Team;
import edu.frc.utn.backend.entities.GrandPrix;

import edu.frc.utn.backend.services.DriverService;
import edu.frc.utn.backend.services.RaceResultService;
import jakarta.persistence.EntityManager;

public class F1StatsService {
    public static void parseRaceResult(String[] campos, EntityManager em) {

        Driver driver = DriverService.findById(campos[0], em);
        if (driver == null) {
            driver = new Driver(
                    campos[5],
                    campos[6],
                    new ArrayList<>());
            DriverService.save(driver, em);
        }

        Team team = TeamService.findByName(campos[7], em);
        if (team == null) {
            team = new Team(
                    null,
                    campos[7],
                    new ArrayList<>());
            TeamService.save(team, em);
        }

        GrandPrix grandPrix = GrandPrixService.findByName(campos[3], em);
        if (grandPrix == null) {
            grandPrix = new GrandPrix(
                    null,
                    campos[3]);
            GrandPrixService.save(grandPrix, em);
        }

        RaceResult raceResult = RaceResultService.findById(campos[0], em);
        if (raceResult == null) {
            raceResult = new RaceResult(Integer.parseInt(campos[0]),
                        Integer.parseInt(campos[1]),
                        Integer.parseInt(campos[2]),
                        grandPrix,
                        LocalDate.parse(campos[4]),
                        driver,
                        team,
                        Integer.parseInt(campos[8]),
                        campos[9] != "" ? Integer.parseInt(campos[9]): null,
                        Integer.parseInt(campos[10]),
                        campos[11] != "" ? Integer.parseInt(campos[11]) : null,
                        Integer.parseInt(campos[12]),
                        campos[13]);
            RaceResultService.save(raceResult, em);
        }

    }

    public static List<Map<String, Object>> getTop5DriversByPoints(EntityManager em, int year) {
        return RaceResultService.findByYear(em, year)
        .stream()
        .collect(
            Collectors.groupingBy(
                RaceResult::getDriver,
                Collectors.summingInt(RaceResult::getPositionsGains)
            )
        )
        .entrySet()
        .stream()
        .sorted(Map.Entry.<Driver,Integer>comparingByValue().reversed())
        .limit(5)
        .map(entry -> {
                    Map<String, Object> result = new LinkedHashMap<>();
                    result.put("driver", entry.getKey());
                    result.put("totalPoints", entry.getValue());
                    return result;
        })
        .toList();
    }

}

