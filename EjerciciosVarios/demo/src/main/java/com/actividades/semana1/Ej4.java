package com.actividades.semana1;

import java.util.Scanner;

public class Ej4 {
    public static void main(String[] args) {
        String nombre;
        int horasTrabajadas;
        int tareasCompletadas;
        try (Scanner miScanner = new Scanner(System.in)) {
            System.out.println("Ingrese su nombre: ");
            nombre = miScanner.next();
            System.out.println("Ingrese la cantidad de horas trabajadas en el día: ");
            horasTrabajadas = miScanner.nextInt();
            System.out.println("Ingrese la cantidad de tareas completadas: ");
            tareasCompletadas = miScanner.nextInt();
        }

        int indiceProductividad = calcularIndiceProductividad(horasTrabajadas, tareasCompletadas);

        System.out.println("********RESULTADOS********");
        System.out.println("Nombre del empleado: " + nombre);
        System.out.println("Horas trabajadas: " + horasTrabajadas);
        System.out.println("Tareas completadas: " + tareasCompletadas);
        System.out.println("Índice de productividad: " + indiceProductividad);
    }

    public static int calcularIndiceProductividad(int horasTrabajadas, int tareasCompletadas) {
        int puntosHoras = (horasTrabajadas - 8) * 5;
        return tareasCompletadas * 10 + puntosHoras;
    }
}
