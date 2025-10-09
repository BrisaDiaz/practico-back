package ar.edu.utn.frc.backend.services;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.HashMap;

import ar.edu.utn.frc.backend.entities.Driver;
import ar.edu.utn.frc.backend.entities.Team;
import ar.edu.utn.frc.backend.entities.RaceResult;
import ar.edu.utn.frc.backend.repositories.Repository;

public class RaceResultService {
        private final Repository<RaceResult, Integer> repository;

        public RaceResultService(Repository<RaceResult, Integer> repository) {
                this.repository = repository;
        }
        public void save(RaceResult raceResult) {
                repository.save(raceResult);
        }

        public List<RaceResult> getAll(int year) {
                return repository.getByYear(year);
        }
        
        public List<RaceResult> getByYear(int year) {
                return repository.getByYear(year);
        }

        public Map<Driver, Integer> getTop5DriversByPoints(int year) {
                return getByYear(year)
                                .stream()
                                .collect(
                                                Collectors.groupingBy(
                                                                RaceResult::getDriver,
                                                                Collectors.summingInt(RaceResult::getPoints)))
                                .entrySet()
                                .stream()
                                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                                .limit(5)
                                .collect(
                                                Collectors.toMap(
                                                                Map.Entry::getKey,
                                                                Map.Entry::getValue,
                                                                (e1, e2) -> e1,
                                                                LinkedHashMap::new // Usa LinkedHashMap para mantener el orden de clasificación
                                                ));
        }
        
        public Map.Entry<Team, Integer> getTopTeamByPoints(int year) {
                return getByYear(year)
                                .stream()
                                .collect(
                                                Collectors.groupingBy(
                                                                RaceResult::getTeam,
                                                                Collectors.summingInt(RaceResult::getPoints)))
                                .entrySet()
                                .stream()
                                .max(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                                .orElse(null);
        }
        
        public Map<String, Map.Entry<Driver, Integer>> getRaceResultsByWinsAndPodiums(int year) {
                Map.Entry<Driver, Integer> winner = getByYear(year)
                                .stream()
                                .collect(
                                                Collectors.groupingBy(
                                                                RaceResult::getDriver,
                                                                Collectors.summingInt(r -> r.isWinner() ? 1 : 0)))
                                .entrySet()
                                .stream()
                                .max(Map.Entry.comparingByValue())
                                .orElse(null);

                Map.Entry<Driver, Integer> podium = getByYear(year)
                                .stream()
                                .collect(
                                                Collectors.groupingBy(
                                                                RaceResult::getDriver,
                                                                Collectors.summingInt(r -> r.isPodium() ? 1 : 0)))
                                .entrySet()
                                .stream()
                                .max(Map.Entry.comparingByValue())
                                .orElse(null);

                Map<String, Map.Entry<Driver, Integer>> result = new HashMap<>();

                result.put("winner", winner);
                result.put("podium", podium);

                return result;
        }
        
        public Map<Team, Float> getTeamsDnfRates(int year) {
                List<RaceResult> results = getByYear(year);
                Map<Team, Integer> dontFinished = results
                                .stream()
                                .collect(
                                                Collectors.groupingBy(
                                                                RaceResult::getTeam,
                                                                Collectors.summingInt(r -> r.isNotFinish() ? 1 : 0)));

                Map<Team, Long> total = results
                                .stream()
                                .collect(
                                                Collectors.groupingBy(
                                                                RaceResult::getTeam,
                                                                Collectors.counting()));

                Map<Team, Float> dnfRates = dontFinished
                                .entrySet()
                                .stream()
                                .collect(
                                                Collectors.toMap(
                                                                Map.Entry::getKey, // Clave: Team
                                                                entry -> {
                                                                        Integer dnfCount = entry.getValue();
                                                                        Long totalCount = total.get(entry.getKey());

                                                                        float dnfRate = (dnfCount.floatValue()
                                                                                        / totalCount.floatValue())
                                                                                        * 100.0f;
                                                                        return dnfRate;
                                                                },
                                                                (existing, replacement) -> existing,
                                                                HashMap::new));

                return dnfRates;
        }

        public Map.Entry<Driver, Float> getDriverWithLowestDnfRate(int year) {
                List<RaceResult> results = getByYear(year);

                Map<Driver, Integer> dontFinished = results
                                .stream()
                                .collect(
                                                Collectors.groupingBy(
                                                                RaceResult::getDriver,
                                                                Collectors.summingInt(r -> r.isNotFinish() ? 1 : 0)));

                Map<Driver, Long> total = results
                                .stream()
                                .collect(
                                                Collectors.groupingBy(
                                                                RaceResult::getDriver,
                                                                Collectors.counting()))
                                .entrySet()
                                .stream()
                                .filter(e -> e.getValue() >= 5)
                                .collect(
                                                Collectors.toMap(
                                                                Map.Entry::getKey,
                                                                Map.Entry::getValue));

                Map.Entry<Driver, Float> minDfnRateDriver = total
                                .entrySet()
                                .stream()
                                .collect(
                                                Collectors.toMap(
                                                                Map.Entry::getKey, // Clave: Driver
                                                                entry -> {
                                                                        Integer dnfCount = dontFinished
                                                                                        .get(entry.getKey());
                                                                        Long totalCount = entry.getValue();

                                                                        float dnfRate = (dnfCount.floatValue()
                                                                                        / totalCount.floatValue())
                                                                                        * 100.0f;
                                                                        return dnfRate;
                                                                },
                                                                (existing, replacement) -> existing,
                                                                HashMap::new))
                                .entrySet()
                                .stream()
                                .min(Map.Entry.comparingByValue())
                                .orElse(null);

                return minDfnRateDriver;
        }

        public Map<String, Map.Entry<String, Double>> getSlowestAndFastestAverageGrandPrix(int year) {
                List<RaceResult> results = getByYear(year);

                Map<String, Double> averageTimes = results
                                .stream()
                                .filter(r -> r.getTimeMs() != null)
                                .collect(
                                                Collectors.groupingBy(
                                                                r -> r.getGrandPrix().getName(),
                                                                Collectors.averagingInt(RaceResult::getTimeMs)
                                                )
                                        );

                Map.Entry<String, Double> fastest = averageTimes
                                .entrySet()
                                .stream()
                                .max(Map.Entry.comparingByValue())
                                .orElse(null);

                Map.Entry<String, Double> slowest = averageTimes
                                .entrySet()
                                .stream()
                                .max(Map.Entry.comparingByValue())
                                .orElse(null);
                Map<String, Map.Entry<String, Double>> slowestAndFastest = new HashMap<>();

                slowestAndFastest.put("slowest", slowest);
                slowestAndFastest.put("fastest", fastest);

                return slowestAndFastest;
        }
        
        public Map.Entry<Driver, Double> getComebackRaceDriver(int year) {
                return getByYear(year)
                .stream()
                .collect(
                        Collectors.groupingBy(
                                RaceResult::getDriver,
                                Collectors.averagingInt(RaceResult::getPositionsGains)
                        )
                )
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                                .orElse(null);
        }
}
