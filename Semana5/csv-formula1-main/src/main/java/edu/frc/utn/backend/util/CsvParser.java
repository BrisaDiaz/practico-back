package edu.frc.utn.backend.util;

import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Map;

import com.opencsv.CSVReaderHeaderAware;

import edu.frc.utn.backend.entities.Driver;
import edu.frc.utn.backend.entities.RaceResult;

import edu.frc.utn.backend.services.F1StatsService;

import jakarta.persistence.EntityManager;

public class CsvParser {
    public static void parseRaceResults(EntityManager em){
         Path path = Path.of("src/main/resources/files/orders.csv");
        try {

            Files.lines(path)
            .skip(1)
            .limit(1000)
            .map(line -> line.split(","))
            .forEach(line -> F1StatsService.parseRaceResult(line, em));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
