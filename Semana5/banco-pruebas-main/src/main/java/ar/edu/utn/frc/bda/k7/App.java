package ar.edu.utn.frc.bda.k7;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class App {

    public static boolean filtrarPorIp(Peticion p) {
        return p.ip().startsWith("200");
    }

    public static void main(String[] args) {

        ParserPeticiones parser = (String linea) -> {
            String[] campos = linea.split(",");

            return new Peticion(
                    campos[0],
                    campos[1],
                    Long.parseLong(campos[2]),
                    Integer.parseInt(campos[3]));
        };

        try {

            LectorPeticiones lector = new LectorPeticiones("./conexiones.csv");
            List<Peticion> todas = lector.leer(parser);

            Predicate<Peticion> filtro = (p) -> p.uri().equalsIgnoreCase("/clientes");

            Predicate<Peticion> filtroIP = App::filtrarPorIp;

            todas.stream()
                    .filter(filtro)
                    .filter(p -> p.status() == 200)
                    .forEach(System.out::println);

            Optional<Peticion> mayor = todas.stream()
                    .max((a, b) -> ((Long) a.tiempoMS()).compareTo(b.tiempoMS()));

            if(mayor.isPresent()) {
                System.out.println("La petición que más demoró es:" + mayor.get());
            }

        } catch (IOException ioe) {
            System.out.println("Error leyendo archivo:" + ioe.getMessage());
        }

    }
}
