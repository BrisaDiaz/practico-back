package ar.edu.utn.frc.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import ar.edu.utn.frc.services.TrackService;

import jakarta.persistence.EntityManager;

public class TxtParser {
    
    public static void parseTraks(EntityManager em) {
        Path path = Path.of("src/main/resources/files/Tracks_Data.txt");
        try {

            Files.lines(path).limit(4000).skip(1).map(line -> line.split("\\|")).forEach(campos -> {
                TrackService.parseTrack(campos, em);
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}
