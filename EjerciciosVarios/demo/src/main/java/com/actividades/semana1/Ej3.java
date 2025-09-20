package com.actividades.semana1;

import java.util.Scanner;

public class Ej3 {
    public static void main(String[] args) {
        
        Scanner miEscaner = new Scanner(System.in);
        
        int n = 0;

        while (n <= 0) {
            System.out.println("Ingrese un número entero positivo: ");
            n = miEscaner.nextInt();
            if (n <= 0) {
                System.out.println("Error: el número debe ser mayor que cero.");
            }
        }
        miEscaner.close();

        for (int i = 1; i < n; i++) {
            boolean esMultiploDe3= i%3 == 0;
            boolean esMultiploDe5= i%5 == 0;

            if (esMultiploDe3 && esMultiploDe5)
                continue;
            if (esMultiploDe3 || esMultiploDe5)
                System.out.println(i);
        }
        
    }
}
