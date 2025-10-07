package ar.edu.utn.frc.menu;

import java.util.Map;

import ar.edu.utn.frc.context.ApplicationContext;
import ar.edu.utn.frc.services.TrackService;
import ar.edu.utn.frc.services.AlbumService;
import ar.edu.utn.frc.services.GenreService;

public class Actions {
    private static final String TRACK_SERVICE_KEY = "trackService";
    private static final String ALBUM_SERVICE_KEY = "albumService";
    private static final String GENRE_SERVICE_KEY = "genreService";

    public TrackService getTrackService(ApplicationContext ctx) {
        return ctx.get(TRACK_SERVICE_KEY, TrackService.class)
                .orElseThrow(() -> new IllegalStateException(TRACK_SERVICE_KEY + " no disponible."));
    }

    public AlbumService getAlbumService(ApplicationContext ctx) {
        return ctx.get(ALBUM_SERVICE_KEY, AlbumService.class)
                .orElseThrow(() -> new IllegalStateException(ALBUM_SERVICE_KEY + " no disponible."));
    }

    public GenreService getGenreService(ApplicationContext ctx) {
        return ctx.get(GENRE_SERVICE_KEY, GenreService.class)
                .orElseThrow(() -> new IllegalStateException(GENRE_SERVICE_KEY + " no disponible."));
    }

    public void showTrackCountAndDuration(ApplicationContext ctx){
        Map<String, Object> results = getTrackService(ctx).getTrackCountAndDuration();
        System.out.println("\n----- INFORME DE TRACKS -----");
        System.out.println("Cantidad total de tracks: " + results.get("totalTracks"));
        System.out.println("Duración total: " + results.get("totalDuration"));
    }

    public void generateGenreTrackFile(ApplicationContext ctx) {
        getGenreService(ctx).generateGenreTrackFile();
    }

    public void showAlbumsOrdered(ApplicationContext ctx){
        Map<String, Object> results = getAlbumService(ctx).getAlbumsOrdered();

        System.out.println("\n----- LISTA DE ÁLBUMES ORDENADOS ALFABÉTICAMENTE -----");
        results.forEach((albumName, data) -> {
            Map<String, Object> albumData = (Map<String, Object>) data;
            System.out.println("Álbum: " + albumName);
            System.out.println("Cantidad de tracks: " + albumData.get("trackCount"));
            System.out.println("Duración total: " + albumData.get("totalDuration"));
            System.out.println("---------------------------");
        });
    }
}
