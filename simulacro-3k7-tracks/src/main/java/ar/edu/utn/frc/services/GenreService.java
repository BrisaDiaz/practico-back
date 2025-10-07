package ar.edu.utn.frc.services;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import ar.edu.utn.frc.entities.Genre;
import ar.edu.utn.frc.repositories.RepositoryInterface;

public class GenreService {
    public final RepositoryInterface<Genre> repository;

    public GenreService(RepositoryInterface<Genre> repository) {
        this.repository = repository;
    }

    public Genre findByName(String name) {
        return repository.findByName(name);
    }

    public List<Genre> findAll() {
        return repository.findAll();
    }

    public void save(Genre genre) {
        repository.save(genre);
    }

    public void generateGenreTrackFile() {
        List<Genre> genres = repository.findAll();
        Map<String, Integer> results = genres.stream()
                .collect(Collectors.toMap(
                        Genre::getName,
                        genre -> genre.getTracks().size()));

        try {
            Path path = Path.of("src/main/resources/files/Generos_Data.csv");

            Files.write(path,
                Stream.concat(
                    Stream.of("GENRE,TRAKS_COUNT"),
                    results.entrySet().stream()
                        .map(entry -> entry.getKey() + "," + entry.getValue())
                ).collect(Collectors.toList())
            );

            System.out.println("\nArchivo generado exitosamente en: " + path.toAbsolutePath());

        } catch (IOException e) {
            System.err.println("\nERROR al escribir el archivo CSV: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
