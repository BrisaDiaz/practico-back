package com.actividades.semana2.biblioteca;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Autor {
    private String id;
    private String nombre;
    private String apellido;
    private int aniosCarrera;

    public boolean tieneTrayectoraMayorA(int anios) {
        return this.getAniosCarrera() >= anios;
    }
}
