package com.actividades.semana1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Ej5 {


    public static void main(String[] args) {
        ArrayList<Integer> notas;
        try (Scanner miScanner = new Scanner(System.in)) {
            notas = new ArrayList<>();
            int nota = 0;
            while (nota != -1) {
                System.out.println("Ingrese una nota o -1 para salir:");
                nota = miScanner.nextInt();
                
                if (nota != -1 && (nota > 10 || nota < 0)) {
                    System.out.println("Error: Solo pueden ingresarse enteros entre 0 y 10.");
                }
                if (nota != -1) {
                    notas.add(nota);
                }
            }
        }
        if (notas.isEmpty()) {
            System.out.println("Error: No se cargó ninguna nota.");
            return;
        }
        
        double promedio = calcularPromedio(notas);
        int notaMax = Collections.max(notas);
        int notaMin = Collections.min(notas);
        int cantAprobadas = 0;
        int cantDesaprobadas = 0;

        for (int num : notas) {
            if (num >= 6) {
                cantAprobadas++;
            } else {
                cantDesaprobadas++;
            }
        }

        System.out.println("\n********RESULTADOS********");
        System.out.println("Nota máxima: " + notaMax);
        System.out.println("Nota mínima: " + notaMin);
        System.out.println("Nota promedio: " + promedio);
        System.out.println("Cantidad de aprobados: " + cantAprobadas);
        System.out.println("Cantidad de desaprobados: " + cantDesaprobadas);
    }

    public static double calcularPromedio(ArrayList<Integer> numeros) {
        int suma = 0;
        int cant = numeros.size();

        if (cant == 0)
            return 0.0;

        for (int nota : numeros) {
            suma += nota;
        }

        return Math.ceil(suma / cant);
    }
    
}
