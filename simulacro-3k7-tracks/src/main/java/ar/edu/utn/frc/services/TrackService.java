package ar.edu.utn.frc.services;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import ar.edu.utn.frc.entities.Genre;
import ar.edu.utn.frc.entities.Track;
import ar.edu.utn.frc.repositories.RepositoryInterface;

public class TrackService {
    public final RepositoryInterface<Track> repository;

    public TrackService(RepositoryInterface<Track> repository) {
        this.repository = repository;
    }

    public Track findById(Integer id) {
        return repository.findById(id);
    }

    public List<Track> findAll() {
        return repository.findAll();
    }

    public void save(Track track) {
        repository.save(track);
    }


    public Map<String, Object> getTrackCountAndDuration() {
        List<Track> tracks = findAll();
        int totalTracks = tracks.size();

        Long miliseconds = tracks.stream().mapToLong(Track::getMiliseconds).sum();

        Long totalSeconds = miliseconds / 1000;
        
        // Conversión y resto
        Long hours = totalSeconds / 3600;
        Long minutes = (totalSeconds % 3600) / 60;
        Long seconds = totalSeconds % 60;
        Long remainingMillis = miliseconds % 1000;

        // Formato H:MM:SS.mmm
        String totalDuration = String.format("%d:%02d:%02d.%03d",
                hours,
                minutes,
                seconds,
                remainingMillis);

        Map<String, Object> result = new HashMap<>();
        result.put("totalTracks", totalTracks);
        result.put("totalDuration", totalDuration);
        return result;
    }
}