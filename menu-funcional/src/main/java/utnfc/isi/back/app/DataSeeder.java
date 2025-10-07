package utnfc.isi.back.app;

import utnfc.isi.back.app.Persona;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DataSeeder {
    private static final Random RANDOM = new Random();
    
    private static final String[] NOMBRES = {"Juan", "María", "Carlos", "Laura", "Pedro", "Sofía", "Martín", "Ana"};
    private static final String[] APELLIDOS = {"García", "Rodríguez", "López", "Martínez", "Pérez", "González", "Sánchez", "Ramírez"};
    private static final String[] CIUDADES = {"Córdoba", "Buenos Aires", "Rosario", "Mendoza", "Salta", "Mar del Plata", "La Plata"};
    private static final int MIN_EDAD = 18;
    private static final int MAX_EDAD = 65;

    /**
     * Rol: Crea una List<Persona> con datos aleatorios razonables.
     * @param cantidad Cantidad de personas a generar.
     * @return List<Persona> con datos aleatorios.
     */
    public static List<Persona> generar(int cantidad) {
        // Usa Streams para generar la lista de personas
        return IntStream.range(0, cantidad)
            .mapToObj(i -> {
                String nombre = NOMBRES[RANDOM.nextInt(NOMBRES.length)];
                String apellido = APELLIDOS[RANDOM.nextInt(APELLIDOS.length)];
                int edad = RANDOM.nextInt(MAX_EDAD - MIN_EDAD + 1) + MIN_EDAD;
                String ciudad = CIUDADES[RANDOM.nextInt(CIUDADES.length)];
                String documento = UUID.randomUUID().toString().substring(0, 8); // Documento aleatorio corto

                return new Persona(documento, nombre, apellido, edad, ciudad);
            })
            .collect(Collectors.toList());
    }
}