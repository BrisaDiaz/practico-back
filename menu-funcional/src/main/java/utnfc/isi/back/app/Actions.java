package utnfc.isi.back.app;

import utnfc.isi.back.menu.ApplicationContext;
import utnfc.isi.back.app.Persona;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Actions {

    private static final String PERSONAS_KEY = "personas";
    private static final String SCANNER_KEY = "in";

    // Método auxiliar para obtener la lista de Personas del contexto
    private List<Persona> getDataset(ApplicationContext ctx) {
        return ctx.get(PERSONAS_KEY, List.class)
            .map(list -> (List<Persona>) list)
            .orElseThrow(() -> new IllegalStateException("Dataset de personas no encontrado en el contexto."));
    }

    // Método auxiliar para obtener el Scanner del contexto
    private Scanner getScanner(ApplicationContext ctx) {
        return ctx.get(SCANNER_KEY, Scanner.class)
            .orElseThrow(() -> new IllegalStateException("Scanner no encontrado en el contexto."));
    }

    // ----------------------------------------------------
    // ACCIONES MÍNIMAS (Implementación con Streams/Collectors)
    // ----------------------------------------------------

    /**
     * 1. Listar: Muestra la cantidad total y los primeros 20 elementos.
     */
    public void listar(ApplicationContext ctx) {
        List<Persona> personas = getDataset(ctx);
        long total = personas.size();
        
        System.out.println("CANTIDAD TOTAL DE ELEMENTOS: " + total + " personas.");
        
        // Uso de Stream: limit(20)
        List<Persona> primeras20 = personas.stream()
            .limit(20)
            .collect(Collectors.toList());

        System.out.println("\n--- PERSONAS ---");
        primeras20.forEach(p -> System.out.println(" - " + p));

        // Criterio de aceptación: indicar si solo se muestran los primeros 20.
        if (total > 20) {
            System.out.println("\n(Nota: Solo se muestran los primeros 20 de " + total + " elementos).");
        }
    }

    /**
     * 2. Buscar: Recibe un texto y filtra por nombre o apellido.
     */
    public void buscar(ApplicationContext ctx) {
        Scanner scanner = getScanner(ctx);
        System.out.print("Ingrese texto a buscar (Nombre/Apellido): ");
        String textoBusqueda = scanner.nextLine().trim().toLowerCase();
        if (textoBusqueda.isEmpty()) {
            System.out.println("No se ingresó texto de búsqueda.");
            return;
        }

        List<Persona> personas = getDataset(ctx);

        // Uso de Stream: filter()
        List<Persona> coincidencias = personas.stream()
            .filter(p -> p.getNombre().toLowerCase().contains(textoBusqueda) || 
                         p.getApellido().toLowerCase().contains(textoBusqueda))
            .collect(Collectors.toList());

        long totalCoincidencias = coincidencias.size();
        
        System.out.println("\nCOINCIDENCIAS ENCONTRADAS: " + totalCoincidencias);

        // Uso de Stream: limit(20)
        coincidencias.stream()
            .limit(20)
            .forEach(p -> System.out.println(" - " + p));
        
        if (totalCoincidencias > 20) {
            System.out.println("\n(Nota: Se listan solo los primeros 20 resultados).");
        }
    }

    /**
     * 3. Top N por edad (desc): Solicita N, ordena y muestra las N personas de mayor edad.
     */
    public void topEdades(ApplicationContext ctx) {
        Scanner scanner = getScanner(ctx);
        int N = -1;

        // Criterio de aceptación: validar entrada numérica
        System.out.print("Ingrese el número N de personas a mostrar (Top N): ");
        try {
            // Leer como línea y usar un nuevo Scanner local para parsear el entero
            String input = scanner.nextLine().trim();
            N = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("⚠️ Entrada inválida. Debe ingresar un número entero.");
            return;
        }

        if (N <= 0) {
            System.out.println("⚠️ El número N debe ser positivo.");
            return;
        }
        
        List<Persona> personas = getDataset(ctx);

        // Uso de Stream: sorted() y limit()
        List<Persona> topN = personas.stream()
            // Ordenar de mayor a menor edad (Comparator.reverseOrder())
            .sorted(Comparator.comparingInt(Persona::getEdad).reversed())
            .limit(N)
            .collect(Collectors.toList());

        System.out.println("\n--- Top " + topN.size() + " Personas por Edad (Descendente) ---");
        // Criterio de aceptación: mostrar resultados con formato uniforme
        topN.forEach(p -> System.out.println(" - " + p));
    }

    /**
     * 4. Conteo por ciudad: Agrupa por ciudad y cuenta cuántas personas hay en cada una.
     */
    public void conteoPorCiudad(ApplicationContext ctx) {
        List<Persona> personas = getDataset(ctx);

        // Uso de Collectors: groupingBy y counting
        Map<String, Long> conteo = personas.stream()
            .collect(Collectors.groupingBy(Persona::getCiudad, Collectors.counting()));

        System.out.println("\n--- Conteo de Personas por Ciudad ---");
        
        // Criterio de aceptación: mostrar el listado ordenado de mayor a menor cantidad
        conteo.entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed()) // Ordenar por cantidad (Value) Desc.
            .forEach(p -> System.out.println(" - " + p));
    }

    /**
     * 5. Estadísticas de edad: Calcula min, max, avg y count sobre el campo edad.
     */
    public void estadisticasEdad(ApplicationContext ctx) {
        List<Persona> personas = getDataset(ctx);

        // Uso de Collectors: summarizingInt()
        java.util.IntSummaryStatistics stats = personas.stream()
            .collect(Collectors.summarizingInt(Persona::getEdad));

        // Criterio de aceptación: mostrar todos los valores en una sola línea clara
        System.out.printf("\n--- Estadísticas de Edad ---\n");
        System.out.printf("Total: %d | Mínima: %d | Promedio: %.2f | Máxima: %d\n",
                stats.getCount(),
                stats.getMin(),
                stats.getAverage(),
                stats.getMax());
    }
}