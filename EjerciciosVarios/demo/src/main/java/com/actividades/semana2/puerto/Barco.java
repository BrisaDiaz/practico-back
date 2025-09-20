package com.actividades.semana2.puerto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Barco {
    private String matricula;
    private int nroMuelle;
    private double capacidad;
    private double costoAlquilerXHora;
    private Capitan capitan;

    public double calcularCostoTotal(int horas) {
        return horas * this.costoAlquilerXHora;
    }
    
    public boolean tieneCapitanAniosExperiencia(int anios) {
        return this.capitan.tieneAniosExperiencia(anios);
    }

    public boolean estaEnPosicionPar() {
        return this.getNroMuelle() % 2 == 0;
    }

    @Override
    public String toString(){
        return String.format("Matrícula: %s - Numero de muelle: %d - Capacidad: %.2f - Costo de alquiler x hora: %.2f .", 
                this.matricula, this.nroMuelle, this.capacidad, this.costoAlquilerXHora);
    }

}

