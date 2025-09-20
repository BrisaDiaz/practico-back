package com.actividades.semana4.figuras;

public class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        super("Clirculo");
        this.radio = radio;
    }
    
    @Override
    public double getArea() {
        return Math.pow(radio, 2) * Math.PI;
    }
}
