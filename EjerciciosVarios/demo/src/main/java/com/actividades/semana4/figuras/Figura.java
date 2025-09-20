package com.actividades.semana4.figuras;

import lombok.Getter;

@Getter
public abstract class Figura implements Comparable<Figura> {
    protected final String nombre;
    protected static int cantFiguras = 0;

    public Figura(String nombre) {
        this.nombre = nombre;
        cantFiguras++;
    }

    public double getArea() {
        return 0.0;
    }

    @Override
    public int compareTo(Figura otra) {
        if (this.getArea() > otra.getArea())
            return 1;
        else if (this.getArea() < otra.getArea())
            return -1;
        return 0;
    }

    @Override
    public String toString() {
        return "Figura: " + this.nombre; 
    }
}
