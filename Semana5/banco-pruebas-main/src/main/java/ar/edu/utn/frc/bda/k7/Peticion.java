package ar.edu.utn.frc.bda.k7;

public record Peticion(
        String uri,
        String ip,
        long tiempoMS,
        int status) {

};
