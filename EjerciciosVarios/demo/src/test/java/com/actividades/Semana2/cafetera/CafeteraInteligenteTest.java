package com.actividades.Semana2.cafetera;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.actividades.semana2.cafetera.CafeteraInteligente;

public class CafeteraInteligenteTest {
    CafeteraInteligente cafetera;

    @BeforeEach
    public void setup() {
        cafetera = new CafeteraInteligente();
        cafetera.setCapacidadMaxima(1000);

    }
    
    @Test
    public void testEstadoInicial() {
        assertTrue(cafetera.isApagada());
        assertEquals(0, cafetera.getCafesServidos());
        assertEquals(0, cafetera.getContenidoActual());
        assertEquals(20, cafetera.getTemperatura());
    }

    @Test
    public void enciendeCorrectamente() {
        cafetera.encender();
        assertTrue(cafetera.isEncendida());
    }

    @Test
    public void noSirveSiNoHayAguaCalienteSuficiente() {
        cafetera.encender();
        cafetera.cargarAgua(50);
        cafetera.servirCafe();
        assertEquals(0, cafetera.getCafesServidos());
        assertEquals(50, cafetera.getContenidoActual());

        cafetera.cargarAgua(50);
        cafetera.servirCafe();
        assertEquals(0, cafetera.getCafesServidos());
        assertEquals(100, cafetera.getContenidoActual());

        cafetera.calentar();
        cafetera.servirCafe();
        assertEquals(60, cafetera.getTemperatura());
        assertEquals(0, cafetera.getCafesServidos());

        cafetera.calentar();
        cafetera.servirCafe();
        assertEquals(100, cafetera.getTemperatura());
        assertEquals(0, cafetera.getContenidoActual());
        assertEquals(1, cafetera.getCafesServidos());
    }

    @Test
    public void noCalientaSiNoEstaEncendidaONoTieneAgua() {
        assertEquals(20, cafetera.getTemperatura());
        cafetera.cargarAgua(500);
        cafetera.calentar();        
        assertEquals(20, cafetera.getTemperatura());
        cafetera.encender();
        cafetera.calentar();
        assertEquals(60, cafetera.getTemperatura());
    }
    
    @Test
    public void noCalientaMasDe100Grados() {
        cafetera.encender();
        cafetera.cargarAgua(500);
        cafetera.calentar();

        assertEquals(60, cafetera.getTemperatura());
        cafetera.calentar();
        assertEquals(100, cafetera.getTemperatura());
        cafetera.calentar();
        assertEquals(100, cafetera.getTemperatura());
    }
}
