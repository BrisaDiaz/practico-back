package com.actividades.semana2.biblioteca;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Libro {
    private String isbn;
    private String titulo;
    private int nroEstante;
    private int paginas;
    private double precioPorDia;
    private Autor autor;

    public double calcularTotalAlquiler(int dias) {
        return dias * this.getPrecioPorDia();
    }

    public boolean autorTieneTrayectoraMayorA(int anios) {
        return this.autor.tieneTrayectoraMayorA(anios);
    }

    public boolean estaEnEstantePar() {
        return this.getNroEstante() % 2 == 0;
    }
    
    @Override
    public String toString(){
        return String.format("ISBN: %s - Título: %s - Nro. de estante: %d - Cantidad de páginas: %d - Precio x Día: $%.2f.", 
                this.isbn, this.titulo, this.nroEstante, this.paginas, this.precioPorDia);
    }
}
