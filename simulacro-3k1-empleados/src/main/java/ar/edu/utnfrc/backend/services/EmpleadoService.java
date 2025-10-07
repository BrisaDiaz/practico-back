package ar.edu.utnfrc.backend.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import ar.edu.utnfrc.backend.entities.Empleado;
import ar.edu.utnfrc.backend.repositories.RepositoryInterface;

public class EmpleadoService {
    private final RepositoryInterface repository;

    public EmpleadoService(RepositoryInterface repository) {
        this.repository = repository;
    }

    public Empleado save(Empleado empleado) {
        return (Empleado) repository.save(empleado);
    }

    public List<Empleado> findAll() {
        return repository.findAll();
    }

    public Map<String, Long> obtenerCantidadEmpleadosDepartamento() {
        return findAll()
                .stream()
                .collect(
                        Collectors.groupingBy(
                                e -> e.getDepartamento().getNombre(),
                                Collectors.counting())
                        );
    }

    public Map<String, Double> obtenerSalarioPromedioPuesto() {
        List<Empleado> empleados = findAll();
        Map<String, Double> acummSueldo = empleados
                .stream()
                .collect(
                        Collectors.groupingBy(
                                e -> e.getPuesto().getNombre(),
                                Collectors.summingDouble(Empleado::calcularSalarioFinal)));

        Map<String, Long> countEmpleados = empleados
                .stream()
                .collect(
                        Collectors.groupingBy(
                                e -> e.getPuesto().getNombre(),
                                Collectors.counting()));

        Map<String, Double> result = new HashMap<>();

        for (Map.Entry<String, Double> entry : acummSueldo.entrySet()) {
            Double totalSueldos = entry.getValue();
            Long totalEmpleados = countEmpleados.get(entry.getKey());

            result.put(entry.getKey(), totalSueldos / totalEmpleados);
        }

        return result;
    }

    public Map<String, Long> obtenerCantidadEmpleadosTipo() {
    return ((Stream<Empleado>) repository.findAll().stream())
            .collect(
                Collectors.groupingBy(
                    e -> e.getEmpleadoFijo() ? "fijos" : "noFijos",
                    Collectors.counting()
                )
            );
    }

    public Map<String, Double> obtenerSalarioFinalEmpleados() {
        return ((Stream<Empleado>) repository.findAll().stream())
            .collect(
                Collectors.toMap(
                    e -> String.format("(ID:%d) %s", e.getId(), e.getNombre()),
                    Empleado::calcularSalarioFinal
                )
            );
    }
}
