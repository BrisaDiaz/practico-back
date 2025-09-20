package com.actividades.semana1;

public class Ej1 
{
    public static void main( String[] args )
    {
        System.out.println("Figura 1:");
        printFig1();
        System.out.println("Figura 2:");
        printFig2();
        System.out.println("Figura 3:");
        printFig3();
        System.out.println("Figura 4:");
        printFig4();
        
    }
    public static void printFig1() {
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 12; j++) {
                boolean es_par = j % 2 == 0;
                char caracter = '*';

                if (es_par) {
                    caracter = ' ';
                }
                if (j == 12) {
                    System.out.println(caracter);
                } else {
                    System.out.print(caracter);
                }
            }
        }
    }

    public static void printFig2() {
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 12; j++) {
                boolean es_par = j % 2 == 0;

                char caracter_par = i % 2 == 0 ? '*' : ' ';
                char caracter_impar = i % 2 == 0 ? ' ' : '*';
                char caracter = caracter_impar;

                if (es_par) {
                    caracter = caracter_par;
                }
                if (j == 12) {
                    System.out.println(caracter);
                } else {
                    System.out.print(caracter);
                }
            }
        }
    }
    
    public static void printFig3() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i * 2; j++) {
                boolean es_par = j % 2 == 0;
                char caracter = '*';

                if (es_par) {
                    caracter = ' ';
                }
                if (j == i * 2) {
                    System.out.println(caracter);
                } else {
                    System.out.print(caracter);
                }
            }
        }
    }

    public static void printFig4() {
       printFig3();
       for (int i = 4; i >= 1; i--) {
            for (int j = 1; j <= i * 2; j++) {
                boolean es_par = j % 2 == 0;
                char caracter = '*';

                if (es_par) {
                    caracter = ' ';
                }
                if (j == i * 2) {
                    System.out.println(caracter);
                } else {
                    System.out.print(caracter);
                }
            }
        } 
    }
}
