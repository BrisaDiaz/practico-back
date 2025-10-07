package edu.frc.utn.backend.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileWriter {
    public static void writeLinesToFile(List<String> lines, String relativePathString) {
        if (lines == null || lines.isEmpty()) {
            System.err.println("\nADVERTENCIA: La lista de líneas está vacía. No se generará el archivo.");
            return;
        }

        try {
            // Convierte la cadena de la ruta en un objeto Path
            Path path = Path.of(relativePathString);
            
            // Asegura que el directorio padre exista antes de escribir el archivo
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }

            // Escribe todas las líneas en el archivo, sobrescribiendo si existe.
            Files.write(path, lines);

            System.out.println("\nArchivo generado exitosamente en: " + path.toAbsolutePath());

        } catch (IOException e) {
            System.err.println("\nERROR al escribir el archivo: " + relativePathString);
            System.err.println("Detalles del error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
