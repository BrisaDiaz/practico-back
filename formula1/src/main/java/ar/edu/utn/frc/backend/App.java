package ar.edu.utn.frc.backend;

import java.util.List;

import ar.edu.utn.frc.backend.context.ApplicationContext;
import ar.edu.utn.frc.backend.menu.Actions;
import ar.edu.utn.frc.backend.menu.Menu;
import ar.edu.utn.frc.backend.menu.MenuOption;
import ar.edu.utn.frc.backend.repositories.DriverRepository;
import ar.edu.utn.frc.backend.repositories.GrandPrixRepository;
import ar.edu.utn.frc.backend.repositories.RaceResultRepository;
import ar.edu.utn.frc.backend.repositories.TeamRepository;
import ar.edu.utn.frc.backend.services.DriverService;
import ar.edu.utn.frc.backend.services.GrandPrixService;
import ar.edu.utn.frc.backend.services.RaceResultService;
import ar.edu.utn.frc.backend.services.TeamService;
import ar.edu.utn.frc.backend.utils.CsvParser;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;

public class App 
{
    public static void main( String[] args )
    {
        var ctx = ApplicationContext.getInstance();
        try(EntityManager em = Persistence
            .createEntityManagerFactory("formula1")
                .createEntityManager()) {

            ctx.put("em", em);

            DriverRepository driverRepository = new DriverRepository();
            DriverService driverService = new DriverService(driverRepository);

            TeamRepository teamRepository = new TeamRepository();
            TeamService teamService = new TeamService(teamRepository);

            GrandPrixRepository grandPrixRepository = new GrandPrixRepository();
            GrandPrixService grandPrixService = new GrandPrixService(grandPrixRepository);

            RaceResultRepository raceResultRepository = new RaceResultRepository();
            RaceResultService raceResultService = new RaceResultService(raceResultRepository);


            ctx.put("driverService", driverService);
            ctx.put("teamService", teamService);
            ctx.put("grandPrixService", grandPrixService);
            ctx.put("raceResultService", raceResultService);

            CsvParser.parse(ctx);
            Actions actions = new Actions();
            List<MenuOption> opciones = List.of(
                    new MenuOption(1, "Mostrar el top 5 de pilotos con más puntos", actions::showTop5RaceResultsByPoints),
                    new MenuOption(2, "Mostrar escudería con más puntos acumulados", actions::showTopTeamByPoints),
                    new MenuOption(3, "Mostrar piloto con más victorias y piloto con más podios", actions::showRaceResultsByWinsAndPodiums),
                    new MenuOption(4, "Mostrar la tasa de DNF por escudería y piloto con menor tasa de DNF", actions::showDnfRates),
                    new MenuOption(5, "Mostrar Gran Premio más 'lento' y más 'rápido' (Tiempo promedio)", actions::showGrandPrixSpeedComparison),
                    new MenuOption(6, "Mostrar piloto 'Remontador' (Mayor promedio de posiciones ganadas)", actions::showComebackRaceResult)
            );
            new Menu("\n=== Menú de Reportes de Temporada ===", opciones).run(ctx);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}

