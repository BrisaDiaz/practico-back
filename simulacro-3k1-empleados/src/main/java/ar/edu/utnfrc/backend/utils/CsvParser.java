package ar.edu.utnfrc.backend.utils;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.time.LocalDate;


import ar.edu.utnfrc.backend.context.ApplicationContext;
import ar.edu.utnfrc.backend.services.DepartamentoService;
import ar.edu.utnfrc.backend.services.EmpleadoService;
import ar.edu.utnfrc.backend.services.PuestoService;
import ar.edu.utnfrc.backend.entities.Departamento;
import ar.edu.utnfrc.backend.entities.Empleado;
import ar.edu.utnfrc.backend.entities.Puesto;

public class CsvParser {
    private static final String CSV_SPLIT_REGEX = ",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)";
    private static final String DEPARTAMENTO_SERVICE_KEY = "departamentoService";
    private static final String PUESTO_SERVICE_KEY = "puestoService";
    private static final String EMPLEADO_SERVICE_KEY = "empleadoService";
    private static final String FILE_URL = "src/main/resources/files/empleados.csv";

    public static void parsepuestos(ApplicationContext ctx) {
        DepartamentoService departamentoService = ctx.get(DEPARTAMENTO_SERVICE_KEY, DepartamentoService.class)
                .orElseThrow(() -> new IllegalStateException(DEPARTAMENTO_SERVICE_KEY + " no disponible."));

        PuestoService puestoService = ctx.get(PUESTO_SERVICE_KEY, PuestoService.class)
                .orElseThrow(() -> new IllegalStateException(PUESTO_SERVICE_KEY + " no disponible."));

        EmpleadoService empleadoService = ctx.get(EMPLEADO_SERVICE_KEY, EmpleadoService.class)
                .orElseThrow(() -> new IllegalStateException(EMPLEADO_SERVICE_KEY+" no disponible."));

        Path path = Path.of(FILE_URL);
        Map<String, Departamento> departamentosMap = new HashMap<>();
        Map<String, Puesto> puestosMap = new HashMap<>();

        try {
            Files.lines(path).limit(2000).skip(1).map(line -> line.split(CSV_SPLIT_REGEX)).forEach(campos -> {

                // --- PUESTO ---
                String nombrePuesto = campos[6].trim();
                Puesto puesto = puestosMap.get(nombrePuesto);
                if (puesto == null) {
                    puesto = Puesto.builder()
                    .id(null)
                    .nombre(nombrePuesto)
                    .build();

                    puesto = puestoService.save(puesto);
                    puestosMap.put(nombrePuesto, puesto);
                }

                // --- DEPARTAMENTO ---
                String nombreDepartamento = campos[5].trim();
                Departamento departamento = departamentosMap.get(nombreDepartamento);

                if (departamento == null) {
                    departamento = Departamento.builder()
                    .id(null)
                    .nombre(nombreDepartamento)
                    .build();

                    departamento = departamentoService.save(departamento);
                    departamentosMap.put(nombreDepartamento, departamento);
                }

                Empleado empleado = Empleado.builder()
                .id(null)
                .nombre(campos[0])
                .edad(Integer.parseInt(campos[1]))
                .fechaIngreso(LocalDate.parse(campos[2]))
                .salario(Double.parseDouble(campos[3]))
                .empleadoFijo(campos[4].equals("1") ? true : false)
                .departamento(departamento)
                .puesto(puesto)
                .build();

                empleado = empleadoService.save(empleado);
                System.out.println(empleado);
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}