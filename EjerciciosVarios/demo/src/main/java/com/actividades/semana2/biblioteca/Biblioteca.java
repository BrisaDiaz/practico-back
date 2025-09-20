package com.actividades.semana2.biblioteca;

import java.io.FileReader;
import java.util.Arrays;
import java.util.Map;

import com.opencsv.CSVReaderHeaderAware;

public class Biblioteca {
    private Libro libros [] = new Libro [1000];
    
    public void cargarDatos() {
        try (CSVReaderHeaderAware reader = new CSVReaderHeaderAware(
                new FileReader("src\\main\\data\\libros.csv"))) {
            Map<String, String> line;
            int contador = 0;

            while ((line = reader.readMap()) != null) {
                String autorId = line.get("autorId");
                String autorNombre = line.get("autorNombre");
                String autorApellido = line.get("autorApellido");
                int autorAniosCarrera = Integer.parseInt(line.get("autorAniosCarrera"));

                Autor autor = new Autor(autorId, autorNombre, autorApellido, autorAniosCarrera);

                String isbn = line.get("isbn");
                String titulo = line.get("titulo");
                int nroEstante = Integer.parseInt(line.get("nroEstante"));
                int paginas = Integer.parseInt(line.get("paginas"));
                double precioPorDia = Double.parseDouble(line.get("precioPorDia"));

                libros[contador] = new Libro(isbn, titulo, nroEstante, paginas, precioPorDia, autor);
                contador++;
            }
            libros = Arrays.copyOfRange(libros, 0, contador);
            
        } catch (Exception e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
    
    public double calcularRecaudacionEstimanda() {
        double recaudacionTotal = 0.0;
        for (Libro libro : this.libros) {
            recaudacionTotal += libro.calcularTotalAlquiler(15);
        }
        return recaudacionTotal;
    }

    public int getCantidadAutoresConMas18AniosCarrera() {
        int contador = 0;
        for (Libro libro : this.libros) {
            if (libro.autorTieneTrayectoraMayorA(18))
                contador++;
        }
        return contador;
    }

    public int calcularPromedioDePaginas() {
        int totalPaginas = 0;
        int contador = 0;
        for (Libro libro : this.libros) {
            if (libro.estaEnEstantePar()) {
                contador++;
                totalPaginas += libro.getPaginas();
            }
        }
        if (contador != 0) {
            return (int) totalPaginas / contador;
        }
        return 0;
        }
}
