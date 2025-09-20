package com.actividades.semana1;

public class Ej2 {
    public static void main(String[] args) {
        System.out.println(validarISBN("0-306-40615-2")); // Debería ser 'true'
        System.out.println(validarISBN("84-8181-227-1")); // Debería ser 'false'
        System.out.println(validarISBN("1-55615-507-7")); // Debería ser 'true'
        System.out.println(validarISBN("1-55615-507-9")); // Debería ser 'false'
        System.out.println(validarISBN("950-07-2749-8")); // Debería ser 'true'
    }
    public static boolean validarISBN(String codigo) {
        int peso = 10;
        int suma = 0;
        for (int i = 0; i < codigo.length(); i++) {
            char caracter = codigo.charAt(i);
            if (Character.isDigit(caracter)) {
                suma += Integer.parseInt(String.valueOf(caracter)) * peso;
                peso--;
            }
        }
        
        return suma % 11 == 0;
    }
}
