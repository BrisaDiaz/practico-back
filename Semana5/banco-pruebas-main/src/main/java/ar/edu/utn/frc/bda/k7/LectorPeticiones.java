package ar.edu.utn.frc.bda.k7;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class LectorPeticiones {

    private final Path nombreArchivo;

    public LectorPeticiones(String nombreArchivo) {
        this.nombreArchivo = Path.of(nombreArchivo);
    }

    public List<Peticion> leer(ParserPeticiones parser) throws IOException {
        return Files.lines(this.nombreArchivo)
                .map(parser::parsear)
                .collect(Collectors.toList());

    }
}
