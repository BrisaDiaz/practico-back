package ar.edu.utn.frc.restaurantes;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import ar.edu.utn.frc.restaurantes.context.ApplicationContext;
import ar.edu.utn.frc.restaurantes.infra.DbInit;
import ar.edu.utn.frc.restaurantes.menu.Actions;

import ar.edu.utn.frc.restaurantes.menu.Menu;
import ar.edu.utn.frc.restaurantes.menu.MenuOption;
import ar.edu.utn.frc.restaurantes.repositories.ClienteRepository;
import ar.edu.utn.frc.restaurantes.repositories.SucursalRepository;
import ar.edu.utn.frc.restaurantes.repositories.PlatoConsumidoRepository;
import ar.edu.utn.frc.restaurantes.services.ClienteService;
import ar.edu.utn.frc.restaurantes.services.SucursalService;
import ar.edu.utn.frc.restaurantes.services.PlatoConsumidoService;
import ar.edu.utn.frc.restaurantes.utils.CsvParser;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;

public class App 
{
    public static void main( String[] args )
    {
        try {
            DbInit.run();
        } catch (SQLException | IOException e) {
            e.printStackTrace();
        }

        var ctx = ApplicationContext.getInstance();
        try(EntityManager em = Persistence
            .createEntityManagerFactory("restaurantes")
                .createEntityManager()) {

            ClienteRepository clienteRepository = new ClienteRepository(em);
            ClienteService clienteService = new ClienteService(clienteRepository);

            SucursalRepository sucursalRepository = new SucursalRepository(em);
            SucursalService sucursalService = new SucursalService(sucursalRepository);

            PlatoConsumidoRepository consumoRepository = new PlatoConsumidoRepository(em);
            PlatoConsumidoService consumoService = new PlatoConsumidoService(consumoRepository);

            ctx.put("clienteService", clienteService);
            ctx.put("sucursalService", sucursalService);
            ctx.put("consumoService", consumoService);

            CsvParser.parseConsumos(ctx);
            Actions actions = new Actions();
            List<MenuOption> opciones = List.of(
                    new MenuOption(1,
                            "Listar todos los clientes con la sucursal a la que pertenecen y los platos consumidos.",
                            actions::listarConsumosDeClientes),
                    new MenuOption(2,
                            "Mostrar el gasto total de cada cliente.",
                            actions::mostrarGastoTotalDeClientes)
            );
            new Menu("========MENÚ DE OPCIONES========", opciones).run(ctx);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
