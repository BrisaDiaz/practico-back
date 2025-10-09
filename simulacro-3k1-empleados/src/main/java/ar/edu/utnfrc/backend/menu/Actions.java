package ar.edu.utnfrc.backend.menu;

import java.util.List;
import java.util.Map;

import ar.edu.utnfrc.backend.context.ApplicationContext;
import ar.edu.utnfrc.backend.services.EmpleadoService;

public class Actions {
    private static final String EMPLEADO_SERVICE_KEY = "empleadoService";

    public EmpleadoService getEmpleadoService(ApplicationContext ctx) {
        return ctx.get(EMPLEADO_SERVICE_KEY, EmpleadoService.class)
                .orElseThrow(() -> new IllegalStateException(EMPLEADO_SERVICE_KEY + " no disponible."));
    }

    public void mostrarCantidadEmpleadosDepartamento(ApplicationContext ctx) {
        Map<String, Long> result = getEmpleadoService(ctx).obtenerCantidadEmpleadosDepartamento();

        for (Map.Entry<String, Long> entry : result.entrySet()) {
            System.out.println("- " + entry.getKey() + ": " + entry.getValue() + " empleados");
        }
    }

    public void mostrarSalarioPromedioPuesto(ApplicationContext ctx) {
        Map<String, Double> result = getEmpleadoService(ctx).obtenerSalarioPromedioPuesto();

        for (Map.Entry<String, Double> entry : result.entrySet()) {
            System.out.println("- " + entry.getKey() + ": $" + entry.getValue());
        }
    }

    public void mostrarCantidadEmpleadosTipo(ApplicationContext ctx) {
        Map<String, Long> result = getEmpleadoService(ctx).obtenerCantidadEmpleadosTipo();

        System.out.println("Cantidad de empleados fijos: " + result.get("fijos"));
        System.out.println("Cantidad de empleados no fijos: " + result.get("noFijos"));
    }

    public void mostrarSalarioFinalEmpleados(ApplicationContext ctx) {
        Map<String, Double> result = getEmpleadoService(ctx).obtenerSalarioFinalEmpleados();

        for (Map.Entry<String, Double> entry : result.entrySet()) {
            System.out.println("- Empleado: " + entry.getKey() + " | Salario: $" + entry.getValue());
        }
    }
}
