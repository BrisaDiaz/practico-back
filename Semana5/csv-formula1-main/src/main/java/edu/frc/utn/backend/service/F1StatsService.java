package edu.frc.utn.backend.service;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;

import org.apache.commons.collections4.map.HashedMap;

import edu.frc.utn.backend.model.Driver;
import edu.frc.utn.backend.model.RaceResult;

public class F1StatsService {
    public Driver[] getTop5Drivers(List<RaceResult> results, Integer season) {
        Driver[] top5Drivers = new Driver[5];
        Map<String, Integer> driversPoints= new HashedMap<>();

        for (RaceResult result : results) {
            
            if (Objects.equals(result.getSeason(), season)) {
                String driverId = result.getDriver().getId();

                if (driversPoints.containsKey(driverId)) {
                    Integer acumPoints = driversPoints.get(driverId) + result.getPoints();
                    driversPoints.put(driverId, acumPoints);
                } else {
                    driversPoints.put(driverId, result.getPoints());
                }
            }
        }
        return top5Drivers;
    }

    public String getMaxPointsTeam(List<RaceResult> results, Integer season) {
        String maxPointTeam = "";
        Integer maxPoints = 0;
        Map<String, Integer> teamsPoints = new HashedMap<>();
        
        for (RaceResult result : results) {
            if (Objects.equals(season, result.getSeason())) {
                String team = result.getTeam();
                 if (teamsPoints.containsKey(team)) {
                    Integer acumPoints = teamsPoints.get(team) + result.getPoints();
                    teamsPoints.put(team, acumPoints);
                } else {
                    teamsPoints.put(team, result.getPoints());
                }
            }
        }

        for (Entry<String, Integer> entry : teamsPoints.entrySet()) {
            if ("".equals(maxPointTeam) || entry.getValue() > maxPoints) {
                maxPointTeam = entry.getKey();
                maxPoints = entry.getValue();
            }
        }
        return maxPointTeam;
    }

    public void getDriverMaxVictoriesAndDriverMaxPodium(List<RaceResult> results) {
        Driver maxPodiumDriver = null;
        Integer maxPodium = 0;
        Driver maxVictoriesDriver = null;
        Integer maxVictoriesInteger = 0;

        Map<Driver, List<Integer>> driversVictoriesAndPodiums = new HashedMap<>();
         

           for (RaceResult result : results) {
                Boolean isPodium = result.isPodium();
                Driver driver= result.getDriver();
                
                 if (driversVictoriesAndPodiums.containsKey(driver)) {
                   ///
                } else {
                }
            }
        }
      
    }
}
