package com.actividades.semana4.figuras;

public class EjercioArrayFiguras {
    public static void main(String[] args) {
        Figura[] vectoFiguras = new Figura[] {
                new Rectangulo(10, 20),
                new Cuadrado(20),
                new Circulo(15)
        };

        double areaTotal = 0;

        for (Figura figura : vectoFiguras) {
            areaTotal += figura.getArea();
        }

        System.out.println("Área total: " + areaTotal);
    }
}
