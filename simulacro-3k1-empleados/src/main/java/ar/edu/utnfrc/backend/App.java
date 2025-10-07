package ar.edu.utnfrc.backend;

import java.util.List;

import ar.edu.utnfrc.backend.context.ApplicationContext;
import ar.edu.utnfrc.backend.menu.Actions;
import ar.edu.utnfrc.backend.menu.Menu;
import ar.edu.utnfrc.backend.menu.MenuOption;
import ar.edu.utnfrc.backend.repositories.EmpleadoRepository;
import ar.edu.utnfrc.backend.repositories.DepartamentoRepository;
import ar.edu.utnfrc.backend.repositories.PuestoRepository;
import ar.edu.utnfrc.backend.services.EmpleadoService;
import ar.edu.utnfrc.backend.services.DepartamentoService;
import ar.edu.utnfrc.backend.services.PuestoService;
import ar.edu.utnfrc.backend.utils.CsvParser;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;

public class App 
{
    public static void main( String[] args )
    {
        var ctx = ApplicationContext.getInstance();
        try(EntityManager em = Persistence
            .createEntityManagerFactory("empleados")
            .createEntityManager()) {

            EmpleadoRepository empleadoRepository = new EmpleadoRepository(em);
            EmpleadoService empleadoService = new EmpleadoService(empleadoRepository);

            DepartamentoRepository departamentoRepository = new DepartamentoRepository(em);
            DepartamentoService departamentoService = new DepartamentoService(departamentoRepository);

            PuestoRepository puestoRepository = new PuestoRepository(em);
            PuestoService puestoService = new PuestoService(puestoRepository);


            ctx.put("empleadoService", empleadoService);
            ctx.put("departamentoService", departamentoService);
            ctx.put("puestoService", puestoService);

            CsvParser.parsepuestos(ctx);

            Actions actions = new Actions();
            List<MenuOption> opciones = List.of(
                    new MenuOption(1, 
                            "Mostrar la cantidad de empleados fijos y no fijos.", 
                            actions::mostrarCantidadEmpleadosTipo),
                    new MenuOption(2, 
                            "Listar cada empleado con su salario final calculado.", 
                            actions::mostrarSalarioFinalEmpleados),
                    new MenuOption(3, 
                            "Mostrar la cantidad de empleados por departamento.", 
                            actions::mostrarCantidadEmpleadosDepartamento),
                    new MenuOption(4, 
                            "Mostrar el salario promedio por puesto.", 
                            actions::mostrarSalarioPromedioPuesto)
            );
            new Menu("========MENÚ DE OPCIONES========", opciones).run(ctx);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
