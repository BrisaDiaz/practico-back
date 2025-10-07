package ar.edu.utn.frc.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import ar.edu.utn.frc.context.ApplicationContext;
import ar.edu.utn.frc.entities.Album;
import ar.edu.utn.frc.entities.Artist;
import ar.edu.utn.frc.entities.Composer;
import ar.edu.utn.frc.entities.Genre;
import ar.edu.utn.frc.entities.MediaType;
import ar.edu.utn.frc.entities.Track;
import ar.edu.utn.frc.services.AlbumService;
import ar.edu.utn.frc.services.ArtistService;
import ar.edu.utn.frc.services.ComposerService;
import ar.edu.utn.frc.services.GenreService;
import ar.edu.utn.frc.services.MediaTypeService;
import ar.edu.utn.frc.services.TrackService;

import jakarta.persistence.EntityManager;

public class TxtParser {
    private static final String TRACK_SERVICE_KEY = "trackService";
    private static final String ALBUM_SERVICE_KEY = "albumService";
    private static final String ARTIST_SERVICE_KEY = "autorService"; // Asumo ArtistService para Artist
    private static final String COMPOSER_SERVICE_KEY = "composerService";
    private static final String GENRE_SERVICE_KEY = "genreService";
    private static final String MEDIATYPE_SERVICE_KEY = "mediaTypeService";

    public static void parseTraks(ApplicationContext ctx) {
        TrackService trackService = ctx.get(TRACK_SERVICE_KEY, TrackService.class)
                .orElseThrow(() -> new IllegalStateException(TRACK_SERVICE_KEY + " no disponible."));
        AlbumService albumService = ctx.get(ALBUM_SERVICE_KEY, AlbumService.class)
            .orElseThrow(() -> new IllegalStateException(ALBUM_SERVICE_KEY + " no disponible."));
        
        ArtistService artistService = ctx.get(ARTIST_SERVICE_KEY, ArtistService.class)
            .orElseThrow(() -> new IllegalStateException(ARTIST_SERVICE_KEY + " no disponible."));
            
        ComposerService composerService = ctx.get(COMPOSER_SERVICE_KEY, ComposerService.class)
            .orElseThrow(() -> new IllegalStateException(COMPOSER_SERVICE_KEY + " no disponible."));
            
        GenreService genreService = ctx.get(GENRE_SERVICE_KEY, GenreService.class)
            .orElseThrow(() -> new IllegalStateException(GENRE_SERVICE_KEY + " no disponible."));
            
        MediaTypeService mediaTypeService = ctx.get(MEDIATYPE_SERVICE_KEY, MediaTypeService.class)
            .orElseThrow(() -> new IllegalStateException(MEDIATYPE_SERVICE_KEY + " no disponible."));

        Path path = Path.of("src/main/resources/files/Tracks_Data.txt");
        try {
            Map<String, Album> albums = new HashMap<>();
            Map<String, Genre> genres = new HashMap<>();
            Map<String, MediaType> mediaTypes = new HashMap<>();
            Map<String, Artist> artists = new HashMap<>();
            Map<String, Composer> composers = new HashMap<>();

            Files.lines(path).limit(4000).skip(1).map(line -> line.split("\\|")).forEach(campos -> {
                {
                    Integer trackId = Integer.parseInt(campos[0]);
                    String trackName = campos[1];
                    String albumName = campos[2];
                    String[] artistsName = campos[3].split(", ");
                    String[] composersName = campos[4].split(", ");
                    Integer miliseconds = Integer.parseInt(campos[5]);
                    String genreName = campos[6];
                    String mediaTypeName = campos[7];

                        Genre genre = genres.computeIfAbsent(genreName, name -> {
                            Genre g = Genre.builder().name(name).build();
                            genreService.save(g);
                            return g;
                        });

                        MediaType mediaType = mediaTypes.computeIfAbsent(mediaTypeName, name -> {
                            MediaType m = MediaType.builder().name(name).build();
                            mediaTypeService.save(m);
                            return m;
                        });

                        Album album = albums.computeIfAbsent(albumName, name -> {
                            Album a = Album.builder().name(name).build();
                            albumService.save(a);
                            return a;
                        });

                        List<Artist> trackArtists = new ArrayList<>();
                        for (String artistName : artistsName) {
                            Artist artist = artists.computeIfAbsent(artistName, name -> {
                                Artist a = Artist.builder().name(name).build();
                                artistService.save(a);
                                return a;
                            });
                            trackArtists.add(artist);
                        }

                        List<Composer> trackComposers = new ArrayList<>();
                        for (String composerName : composersName) {
                            Composer composer = composers.computeIfAbsent(composerName, name -> {
                                Composer c = Composer.builder().name(name).build();
                                composerService.save(c);
                                return c;
                            });
                            trackComposers.add(composer);
                        }

                        Track track = Track.builder()
                            .id(trackId)
                            .name(trackName)
                            .miliseconds(miliseconds)
                            .genre(genre)
                            .mediaType(mediaType)
                            .album(album)
                            .artists(trackArtists)
                            .composers(trackComposers)
                            .build();
                        
                        trackService.save(track);

                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}
