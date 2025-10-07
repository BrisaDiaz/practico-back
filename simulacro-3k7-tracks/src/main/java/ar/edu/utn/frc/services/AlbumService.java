package ar.edu.utn.frc.services;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import ar.edu.utn.frc.entities.Album;
import ar.edu.utn.frc.repositories.RepositoryInterface;

public class AlbumService {
    public final RepositoryInterface<Album>  repository;

    public AlbumService(RepositoryInterface<Album> repository) {
        this.repository = repository;
    }

    public Album findByName(String name) {
        return repository.findByName(name);
    }

    public List<Album> findAll() {
        return repository.findAll();
    }

    public void save(Album album) {
        repository.save(album);
    }

    public Map<String, Object> getAlbumsOrdered() {
        List<Album> albums = findAll();

        List<Map.Entry<String, Integer>> cantTracksInAlbums = albums.stream()
                .collect(
                        Collectors.groupingBy(
                                Album::getName,
                                Collectors.summingInt(album -> album.getTracks().size())))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey())
                .toList();

        List<Map.Entry<String, String>> albumsTotalDuration = albums.stream()
                .collect(Collectors.toMap(
                        Album::getName,
                        Album::getFormattedDuration))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<String, String>comparingByKey())
                .toList();

        Map<String, Object> results = new LinkedHashMap<>();

        for (int i = 0; i < cantTracksInAlbums.size(); i++) {
            String albumName = cantTracksInAlbums.get(i).getKey();
            Integer trackCount = cantTracksInAlbums.get(i).getValue();
            String totalDuration = albumsTotalDuration.get(i).getValue();
            results.put(albumName, Map.of("trackCount", trackCount, "totalDuration", totalDuration));
        }

        return results;
    }
}