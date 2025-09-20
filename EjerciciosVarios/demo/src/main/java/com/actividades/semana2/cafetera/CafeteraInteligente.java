package com.actividades.semana2.cafetera;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

enum EstadoCafetera {
    Encendida,
    Apagada
}

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CafeteraInteligente {
    private String marca;
    private String modelo;
    private int capacidadMaxima; // en mililitros
    private int contenidoActual = 0; // en mililitros
    private EstadoCafetera estado = EstadoCafetera.Apagada;
    private int cafesServidos = 0;
    private int temperatura = 20; // en grados Celsius

    public boolean setTemperatura(int temperatura) {
        if (temperatura >= 20 || temperatura <= 100) {
            return false;
        }
        this.temperatura = temperatura;
        return true;
    }

    // Control de encendido y apagado
    public void encender() {
        this.estado = EstadoCafetera.Encendida;
    }

    public void apagar() {
        this.estado = EstadoCafetera.Apagada;
        this.cafesServidos = 0;
    }

    public boolean isEncendida() {
        return this.estado == EstadoCafetera.Encendida;
    }

    public boolean isApagada() {
        return this.estado == EstadoCafetera.Apagada;
    }
    
    public boolean tieneAgua() {
        return this.contenidoActual > 0;
    }

    // Operaciones
    public boolean cargarAgua(int cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        if (this.contenidoActual + cantidad > this.capacidadMaxima) {
           return false;
        }
        this.contenidoActual += cantidad;
        return true;
    }

    public boolean calentar() {
        if (this.isApagada() || !this.tieneAgua()) {
            return false;
        }
        int nuevaTemperatura = this.temperatura + 40;

        if(nuevaTemperatura > 100){
            this.temperatura = 100 ;
        } else {
            this.temperatura = nuevaTemperatura;
        }
        return true;
    }

    public boolean servirCafe() {
        if (this.isApagada()) {
           return false;
        }
        if (this.contenidoActual < 100) {
            return false;
        }
        if (this.temperatura < 90) {
            return false;
        }
        this.cafesServidos++;
        this.contenidoActual -= 100;
        return true;
    }
    @Override
    public String toString() {
        return String.format("Cafetera %s %s - Agua: %d ml - Temperatura: %d°C, Cafés Servidos: %d - Estado: %s",
                this.marca, this.modelo,  this.contenidoActual, this.temperatura, this.cafesServidos, this.isEncendida() ? "Encendida" : "Apagada");
    }
}

