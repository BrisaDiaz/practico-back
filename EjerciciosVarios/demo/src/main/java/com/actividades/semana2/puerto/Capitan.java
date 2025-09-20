package com.actividades.semana2.puerto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class Capitan {
    private String id;
    private String nombre;
    private String apellido;
    private int antiguedad;

    public boolean tieneAniosExperiencia(int anios) {
        return this.getAntiguedad() > anios;
    }
}
