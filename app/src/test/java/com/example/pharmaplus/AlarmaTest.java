package com.example.pharmaplus;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

/**
 * Tests unitarios para la clase Alarma
 * Verifica el correcto funcionamiento del modelo y sus métodos
 */
public class AlarmaTest {

    private Alarma alarma;

    @Before
    public void setUp() {
        alarma = new Alarma();
    }

    /**
     * Test 1: Verifica que se pueda crear una alarma
     */
    @Test
    public void testCrearAlarma() {
        assertNotNull("La alarma debe ser creada", alarma);
    }

    /**
     * Test 2: Verifica el estado inicial de una alarma
     */
    @Test
    public void testEstadoInicial() {
        assertFalse("Una alarma nueva no debe estar leída", alarma.isLeida());
        assertFalse("Una alarma nueva no debe estar completada", alarma.isCompletada());
    }

    /**
     * Test 3: Verifica getTipoFormateado para "stock-agotado"
     */
    @Test
    public void testTipoFormateado_StockAgotado() {
        alarma.setTipo("stock-agotado");
        assertEquals("Debe formatear a 'Stock Agotado'",
                "Stock Agotado",
                alarma.getTipoFormateado());
    }

    /**
     * Test 4: Verifica getTipoFormateado para "stock-bajo"
     */
    @Test
    public void testTipoFormateado_StockBajo() {
        alarma.setTipo("stock-bajo");
        assertEquals("Debe formatear a 'Stock Bajo'",
                "Stock Bajo",
                alarma.getTipoFormateado());
    }

    /**
     * Test 5: Verifica getTipoFormateado para "proximo-vencer"
     */
    @Test
    public void testTipoFormateado_ProximoVencer() {
        alarma.setTipo("proximo-vencer");
        assertEquals("Debe formatear a 'Próximo a Vencer'",
                "Próximo a Vencer",
                alarma.getTipoFormateado());
    }

    /**
     * Test 6: Verifica getTipoFormateado para "contrato-vencer"
     */
    @Test
    public void testTipoFormateado_ContratoVencer() {
        alarma.setTipo("contrato-vencer");
        assertEquals("Debe formatear a 'Contrato por Vencer'",
                "Contrato por Vencer",
                alarma.getTipoFormateado());
    }

    /**
     * Test 7: Verifica getTipoFormateado para tipo desconocido
     */
    @Test
    public void testTipoFormateado_TipoDesconocido() {
        String tipoRaro = "tipo-desconocido";
        alarma.setTipo(tipoRaro);
        assertEquals("Debe devolver el tipo sin formatear",
                tipoRaro,
                alarma.getTipoFormateado());
    }

    /**
     * Test 8: Verifica cambio de estado de leída
     */
    @Test
    public void testCambiarEstadoLeida() {
        alarma.setLeida(true);
        assertTrue("La alarma debe estar marcada como leída", alarma.isLeida());
    }

    /**
     * Test 9: Verifica cambio de estado de completada
     */
    @Test
    public void testCambiarEstadoCompletada() {
        alarma.setCompletada(true);
        assertTrue("La alarma debe estar marcada como completada", alarma.isCompletada());
    }

    /**
     * Test 10: Verifica asignación de producto ID
     */
    @Test
    public void testAsignarProductoId() {
        Long productoId = 5L;
        alarma.setProductoId(productoId);
        assertEquals("El producto ID debe coincidir", productoId, alarma.getProductoId());
    }

    /**
     * Test 11: Verifica alarma completa
     */
    @Test
    public void testAlarmaCompleta() {
        alarma.setId(1L);
        alarma.setTipo("stock-bajo");
        alarma.setProductoId(10L);
        alarma.setLeida(false);
        alarma.setCompletada(false);

        assertNotNull(alarma.getId());
        assertNotNull(alarma.getTipo());
        assertNotNull(alarma.getProductoId());
        assertEquals("Stock Bajo", alarma.getTipoFormateado());
    }
}