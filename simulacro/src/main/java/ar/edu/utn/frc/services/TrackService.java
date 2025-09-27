package ar.edu.utn.frc.services;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import ar.edu.utn.frc.entities.Album;
import ar.edu.utn.frc.entities.Artist;
import ar.edu.utn.frc.entities.Composer;
import ar.edu.utn.frc.entities.Genre;
import ar.edu.utn.frc.entities.MediaType;
import ar.edu.utn.frc.entities.Track;
import ar.edu.utn.frc.repositories.TrackRepository;
import jakarta.persistence.EntityManager;

public class TrackService {
    public static void parseTrack(String[] campos, EntityManager em) {
        // TRACK_ID|NAME|ALBUM|ARTIST_NAME|COMPOSER|MILLISECONDS|GENRE|MEDIA_TYPE
        // 1|For Those About To Rock (We Salute You)|For Those About To Rock We Salute You|AC/DC|Angus Young, Malcolm Young, Brian Johnson|343719|Rock|MPEG audio file
        // 6|Put The Finger On You|For Those About To Rock We Salute You|AC/DC|Angus Young, Malcolm Young, Brian Johnson|205662|Rock|MPEG audio file
        
        // 1. Extracción y conversión de datos.
        Integer trackId = Integer.parseInt(campos[0]);
        String trackName = campos[1];
        String albumName = campos[2];
        String[] artistsName = campos[3].split(", ");
        String[] composersName = campos[4].split(", ");
        Integer miliseconds = Integer.parseInt(campos[5]);
        String genreName = campos[6];
        String mediaTypeName = campos[7];
        
        // 2. Manejo de entidades asociadas (Asegurar Unicidad: Find or Create/Save)
        
        // 2.1. Genre
        // La lógica asume que GenreService.findByName() y GenreService.save() están implementados.
        Genre genre = GenreService.findByName(genreName, em);
        if (genre == null) {
            // Se crea la instancia nueva (ID=null, tracks vacía)
            genre = new Genre(null, genreName, new ArrayList<>());
            GenreService.save(genre, em);
            // Se recupera la instancia gestionada con el ID generado después de guardarla
            genre = GenreService.findByName(genreName, em);
        }

        // 2.2. MediaType
        MediaType mediaType = MediaTypeService.findByName(mediaTypeName, em);
        if (mediaType == null) {
            mediaType = new MediaType(null, mediaTypeName);
            MediaTypeService.save(mediaType, em);
            mediaType = MediaTypeService.findByName(mediaTypeName, em);
        }

        // 2.3. Album
        Album album = AlbumService.findByName(albumName, em);
        if (album == null) {
            album = new Album(null, albumName, new ArrayList<>());
            AlbumService.save(album, em);
            album = AlbumService.findByName(albumName, em);
        }

        // 2.4. Artists (Puede haber múltiples)
        List<Artist> artists = new ArrayList<>();
        for (String artistName : artistsName) {
            if (artistName.trim().isEmpty()) continue;
            String cleanName = artistName.trim();
            Artist artist = ArtistService.findByName(cleanName, em);
            if (artist == null) {
                // Se asume constructor con (id, name, performedTracks, composedTracks)
                artist = new Artist(null, cleanName, new ArrayList<>());
                ArtistService.save(artist, em);
                artist = ArtistService.findByName(cleanName, em);
            }
            artists.add(artist);
        }

        // 2.5. Composers (Puede haber múltiples)
        List<Composer> composers = new ArrayList<>();
        for (String composerName : composersName) {
            if (composerName.trim().isEmpty())
                continue;
            String cleanName = composerName.trim();
            Composer composer = ComposerService.findByName(cleanName, em);
            if (composer == null) {
                // Se asume constructor con (id, name, composedTracks)
                composer = new Composer(null, cleanName, new ArrayList<>());
                ComposerService.save(composer, em);
                composer = ComposerService.findByName(cleanName, em);
            }
            composers.add(composer);
        }

        // 3. Creación de la entidad Track
        Track track = new Track(trackId, trackName, miliseconds, artists, composers, genre, mediaType, album);
        System.out.println("Parsed Track: " + track);

        // 4. Guardar el Track (usando merge en el repository para manejar el ID)
        save(track, em);
    }

    public static Track findById(Integer id, EntityManager em) {
        TrackRepository repository = new TrackRepository(em);
        return repository.findById(id);
    }

    public static List<Track> findAll(EntityManager em) {
        TrackRepository repository = new TrackRepository(em);
        return repository.findAll();
    }

    public static void save(Track track, EntityManager em) {
        TrackRepository repository = new TrackRepository(em);
        if(repository.findById(track.getId()) == null) {
            repository.save(track);
        }
    }

    public static Map<String, Object> getAlbumsOrdered(EntityManager em) {
        List<Album> albums = AlbumService.findAll(em);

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


    public static Map<String, Object> getTrackCountAndDuration(EntityManager em) {
        List<Track> tracks = findAll(em);
        int totalTracks = tracks.size();
        int totalMilliseconds = tracks.stream().mapToInt(Track::getMiliseconds).sum();
        int minutes = totalMilliseconds / 60000;
        int seconds = (totalMilliseconds % 60000) / 1000;
        int millis = totalMilliseconds % 1000;

        Map<String, Object> result = new HashMap<>();
        result.put("totalTracks", totalTracks);
        result.put("totalDuration", String.format("%d:%02d.%03d", minutes, seconds, millis));
        return result;
    }

    public static void generateGenreTrackFile(EntityManager em) {
        List<Genre> genres = GenreService.findAll(em);
        Map<String, Integer> results = genres.stream()
                .collect(Collectors.toMap(
                        Genre::getName,
                        genre -> genre.getTracks().size()));

        try {
            Path path = Path.of("src/main/resources/files/Generos_Data.csv");

            // Versión más eficiente usando Files.write con Stream directamente
            Files.write(path,
                Stream.concat(
                    Stream.of("GENRE,TRAKS_COUNT"), // Encabezado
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
