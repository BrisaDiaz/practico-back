package edu.frc.utn.backend.util;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.Map;

import com.opencsv.CSVReaderHeaderAware;

import edu.frc.utn.backend.model.Driver;
import edu.frc.utn.backend.model.RaceResult;

public class CsvParser {
    private ArrayList<RaceResult> raceResults = new ArrayList<>();
    public void caragarDatos() 
    {
        try (CSVReaderHeaderAware reader = new CSVReaderHeaderAware(
                new FileReader("src\\main\\resources\\files\\results.csv"))) {
            Map<String, String> line;

            while ((line = reader.readMap()) != null) {
                String time = line.get("time_ms");
                String position = line.get("position");
                Driver driver = new Driver(
                      line.get("driver_id"),
                    line.get("driver_name")
                );
                RaceResult result = new RaceResult(Integer.parseInt(line.get("id_result")),
                        Integer.parseInt(line.get("season")),
                        Integer.parseInt(line.get("round")),
                        line.get("grand_prix"),
                        line.get("date"),
                        driver,
                        line.get("team"),
                        Integer.parseInt(line.get("grid")),
                        position != "" ? Integer.parseInt(line.get("position")): null,
                        Integer.parseInt(line.get("laps")),
                        time != "" ? Integer.parseInt(line.get("time_ms")) : null,
                        Integer.parseInt(line.get("points")),
                        line.get("status"));

                this.raceResults.add(result);
            }

            reader.close();
        } catch (Exception e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    public ArrayList<RaceResult> getRaceResults() {
        return this.raceResults;
    }
}
