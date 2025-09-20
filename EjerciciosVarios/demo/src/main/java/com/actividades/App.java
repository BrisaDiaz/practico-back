package com.actividades;

import com.actividades.semana4.figuras.Cuadrado;
import com.actividades.semana4.figuras.Rectangulo;

public class App 
{
   public static void main(String[] args) {
      // float [][] matriz1 = new float[][]{
      //    {1,2,3},
      //    {4,5,6}
      // };
      // float [][] matriz2 = new float[][]{
      //    {7,8},
      //    { 9, 10 },
      //    {11, 12}     
      // };
      // Matriz miMatriz1 = new Matriz(matriz1);
      // Matriz miMatriz2 = new Matriz(matriz2);

      // Matriz resultado = miMatriz1.multiplicar(miMatriz2);
      // System.out.println(resultado.toString());
     

      
      Rectangulo r = new Rectangulo(20, 10);
      System.out.println(r);
      System.out.println("Área: " + r.getArea());

      if (r instanceof Rectangulo) {
         System.out.println("Es un rectángulo");
      }
      Cuadrado c = new Cuadrado(20);
      System.out.println(c);
      System.out.println("Área: " + c.getArea());

   }
}
