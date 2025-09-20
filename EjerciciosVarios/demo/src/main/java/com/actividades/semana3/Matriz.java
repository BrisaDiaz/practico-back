package com.actividades.semana3;

public class Matriz {


    private float[][] valores;
    private int cantidadFilas;
    private int cantidadColumnas;

    public int getCantidadColumnas() {
        return this.cantidadColumnas;
    }
    public int getCantidadFilas() {
        return this.cantidadFilas;
    }

    public Matriz(float[][] valores) {
        this.valores = valores;
        this.cantidadFilas = valores.length;
        this.cantidadColumnas = valores[0].length;
    }

    public Matriz(int cantidadFilas, int cantidadColumnas) {
        this.valores = new float[cantidadFilas][cantidadColumnas];
        this.cantidadFilas = cantidadFilas;
        this.cantidadColumnas = cantidadColumnas;
    }

    public void set(int f, int c, float valor) {
        this.valores[f][c] = valor;

    }
    public float get(int f, int c) {
        return this.valores[f][c];

    }

    public Matriz multiplicar(Matriz otra) {
        Matriz resultado = new Matriz(this.getCantidadFilas(), otra.getCantidadColumnas());
        if (this.getCantidadColumnas() != otra.getCantidadFilas())
            throw new IllegalStateException("La cantidad de columnas de la matriz debe ser igual a " + this.getCantidadColumnas());

        for (int f1 = 0; f1 < resultado.getCantidadFilas(); f1++) {
             for (int c2 = 0; c2 < resultado.getCantidadColumnas(); c2++) {
                float valor = 0;
                 for (int f2 = 0; f2 < otra.getCantidadFilas(); f2++) {
                    valor += this.get(f1, f2) * otra.get(f2, c2);
                }
                resultado.set(f1, c2, valor);
            }
        }
        return resultado;
    }

    @Override
    public String toString() {
        String matriz = "";
        for (int i = 0; i < this.cantidadFilas; i++) {
            
            for (int j = 0; j < this.cantidadColumnas; j++) {
                matriz += valores[i][j] + " ";
            }
            matriz += "\n";
        }
        return matriz;
    }
}
