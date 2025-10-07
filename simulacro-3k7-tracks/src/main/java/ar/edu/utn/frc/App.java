package ar.edu.utn.frc;

import java.util.List;

import ar.edu.utn.frc.context.ApplicationContext;
import ar.edu.utn.frc.menu.Actions;
import ar.edu.utn.frc.menu.Menu;
import ar.edu.utn.frc.menu.MenuOption;
import ar.edu.utn.frc.utils.TxtParser;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;

import ar.edu.utn.frc.repositories.*;
import ar.edu.utn.frc.services.*;

public class App
{
    public static void main( String[] args )
    {
        try(EntityManager em = Persistence
            .createEntityManagerFactory("radio")
                .createEntityManager()) {

            var ctx = ApplicationContext.getInstance();

            TrackRepository trackRepository = new TrackRepository(em);
            TrackService trackService = new TrackService(trackRepository);
            ctx.put("trackService", trackService);

            AlbumRepository albumRepository = new AlbumRepository(em);
            AlbumService albumService = new AlbumService(albumRepository);
            ctx.put("albumService", albumService);

            ArtistRepository autorRepository = new ArtistRepository(em);
            ArtistService autorService = new ArtistService(autorRepository);
            ctx.put("autorService", autorService);

            ComposerRepository composerRepository = new ComposerRepository(em);
            ComposerService composerService = new ComposerService(composerRepository);
            ctx.put("composerService", composerService);

            MediaTypeRepository mediaTypeRepository = new MediaTypeRepository(em);
            MediaTypeService mediaTypeService = new MediaTypeService(mediaTypeRepository);
            ctx.put("mediaTypeService", mediaTypeService);

            GenreRepository genreRepository = new GenreRepository(em);
            GenreService genreService = new GenreService(genreRepository);
            ctx.put("genreService", genreService);

            TxtParser.parseTraks(ctx);

            Actions actions = new Actions();
            List<MenuOption> opciones = List.of(
                    new MenuOption(1,
                            "Mostrar cantidad de tracks y duración total.",
                            actions::showTrackCountAndDuration),
                    new MenuOption(2,
                            "Generar archivo de tracks por género.",
                            actions::generateGenreTrackFile),
                    new MenuOption(3,
                            "Mostrar lista de álbumes ordenados alfabéticamente.",
                            actions::showAlbumsOrdered)
            );
            new Menu("========MENÚ DE OPCIONES========", opciones).run(ctx);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
