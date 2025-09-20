package com.actividades.semana1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ej6 {
    public static void main(String[] args) throws FileNotFoundException {
        int cantNum = 0;
        int suma = 0;
        int cantLineasInvalidas = 0;
        int cantPares = 0;
        try (Scanner miScanner = new Scanner(new File("demo\\src\\main\\data\\numeros.txt"))) {
            while (miScanner.hasNextLine()) {

                try {
                    int num = Integer.parseInt(miScanner.nextLine());
                    cantNum++;
                    suma += num;
                    if (num % 2 == 0) {
                        cantPares++;
                    }

                } catch (NumberFormatException e) {
                      cantLineasInvalidas++;
                }
              }
            
                miScanner.close();
                System.out.println("\n********RESULTADOS********");
                System.out.println("Cantidad de números leídos: " + cantNum);
                System.out.println("Cantidad total de líneas no válidas: " + cantLineasInvalidas);
                System.out.println("Cantidad de números pares: " + cantPares);
                System.out.println("Cantidad de números impares: " + (cantNum-cantPares));
                if (cantNum > 0) {
                    System.out.println("Promedio de desaprobados: " + (suma / cantNum));
                } else {
                    System.out.println("No se leyeron números para calcular el promedio.");
                }            
        } catch (FileNotFoundException e) {
            System.out.println("Error: El arquivo no existe. " + e.getMessage());
        }


    }
    
}
