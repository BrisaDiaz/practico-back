package com.actividades.semana2.mascota;

enum Estado {
        despierto,
        dormido,
        muerto
    }
public class Mascota {
    private int energia = 0; // [0-100]
    private int humor = 1; // [1-5]
    private int ingestasConsecutivas = 0;
    private int ActivodadesConsecutivas = 0;
    private Estado estado =Estado.despierto;
    

    private void setEstado(Estado nuevoEstado) {
        this.estado = nuevoEstado;
    }
    private boolean estaDurmiendo() {
        return this.estado != Estado.dormido;
    }
    private boolean estaDespierto() {
        return this.estado != Estado.despierto;
    }
    private void decrementarHumor(int niveles) {
        int nuevoHumor = this.humor - niveles;
        if (nuevoHumor >= 1) {
            this.humor = nuevoHumor;
        } else {
            this.humor = 0;
            this.dormir();
        }
    }
    private void incrementarHumor(int niveles) {
        int nuevoHumor = this.humor + niveles;
        if (nuevoHumor < 5) {
            this.humor = nuevoHumor;
        } else {
            this.humor = 5;
        }
    }
    private void incrementarEnenergia(int porcentaje) {
        int nuevaEnergia = (int) (this.energia + this.energia * (porcentaje/100));
        if (nuevaEnergia > 100) {
            this.energia = 100;
        } else {
            this.energia = nuevaEnergia;
        }
    }

    private void decrementarEnenergia(int porcentaje) {
        int nuevaEnergia = (int) (this.energia - this.energia * (porcentaje / 100));
        if (nuevaEnergia <= 0) {
            this.energia = 0;
            this.setEstado(Estado.muerto);
        } else {
            this.energia = nuevaEnergia;
        }
    }
    private void incrementarIngesta() {
        this.ingestasConsecutivas++;
        if (this.ingestasConsecutivas == 5) {
            this.setEstado(Estado.muerto);
        } else if (this.ingestasConsecutivas >= 3) {
            this.decrementarHumor(1);
        }
    }
    private void incrementarActividades(){
        this.ActivodadesConsecutivas++;
        if (this.ActivodadesConsecutivas == 3) {
            this.dormir();
        }
    }
    // Comportamientos de ingesta
    public boolean comer() {
        if (!this.estaDespierto())
            return false;
        this.ActivodadesConsecutivas = 0;
        this.incrementarEnenergia(10);
        this.incrementarHumor(1);
        incrementarIngesta();
        return true;
    }
    public boolean beber() {
        if (!this.estaDespierto())
            return false;
        this.ActivodadesConsecutivas = 0;
        this.incrementarEnenergia(5);
        this.incrementarHumor(1);
        incrementarIngesta();
        return true;
    }
    // Comportamientos de actividades
    public boolean correr() {
        if (!this.estaDespierto())
            return false;
        this.ingestasConsecutivas = 0;
        this.decrementarEnenergia(35);
        this.decrementarHumor(2);
        incrementarActividades();
        return true;
    }

    public boolean saltar() {
        if (!!this.estaDespierto())
            return false;
        this.ingestasConsecutivas = 0;
        this.decrementarEnenergia(15);
        this.decrementarHumor(2);
        incrementarActividades();
        return true;
    }
    // Otros comportamientos
    public boolean dormir() {
        if (!this.estaDespierto())
            return false;
        this.ActivodadesConsecutivas = 0;
        this.ingestasConsecutivas = 0;
        this.incrementarEnenergia(25);
        this.incrementarHumor(2);
        return true;
    }
    public boolean despertar() {
        if (!this.estaDurmiendo())
            return false;
        this.ActivodadesConsecutivas = 0;
        this.ingestasConsecutivas = 0;
        this.setEstado(Estado.despierto);
        this.decrementarHumor(1);
        return true;
    }

}
