package com.actividades.semana4.figuras;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EjercicioArrayListFiguras {
    public static void main(String[] args) {
        List<Figura> listaFiguras = new ArrayList<>();
        listaFiguras.add(new Rectangulo(10,20));
        listaFiguras.add(new Cuadrado(20));
        listaFiguras.add(new Circulo(15));

        double areaTotal = 0;

        for (Figura figura : listaFiguras) {
            areaTotal += figura.getArea();
        }

        System.out.println("Área total: " + areaTotal);

        Map<String, Figura> mapaFiguras = new HashMap<>();
        mapaFiguras.put("Living", new Cuadrado(4));
        mapaFiguras.put("Cocina", new Rectangulo(6,7));
        mapaFiguras.put("Garage", new Rectangulo(4, 7));
        
        Figura cocina = mapaFiguras.get("Cocina");
        System.out.println("Cocina: "+ cocina);

    }
}