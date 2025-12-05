package com.example.pharmaplus;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

/**
 * Tests unitarios para la clase Producto
 */
public class ProductoTest {

    private Producto producto;

    @Before
    public void setUp() {
        producto = new Producto();
    }

    /**
     * Test 1: Verifica que se pueda crear un producto
     */
    @Test
    public void testCrearProducto() {
        assertNotNull("El producto debe ser creado", producto);
    }

    /**
     * Test 2: Verifica setters y getters de ID
     */
    @Test
    public void testSetYGetId() {
        producto.setId(1L);
        assertEquals("El ID debe ser 1", Long.valueOf(1L), producto.getId());
    }

    /**
     * Test 3: Verifica setters y getters de nombre
     */
    @Test
    public void testSetYGetNombre() {
        String nombre = "Ibuprofeno 400mg";
        producto.setNombreProducto(nombre);
        assertEquals("El nombre debe coincidir", nombre, producto.getNombreProducto());
    }

    /**
     * Test 4: Verifica setters y getters de categoría
     */
    @Test
    public void testSetYGetCategoria() {
        String categoria = "Analgésico";
        producto.setCategoria(categoria);
        assertEquals("La categoría debe coincidir", categoria, producto.getCategoria());
    }

    /**
     * Test 5: Verifica que el stock sea positivo o cero
     */
    @Test
    public void testStockNoNegativo() {
        producto.setStock(0);
        assertTrue("El stock debe ser mayor o igual a cero", producto.getStock() >= 0);

        producto.setStock(100);
        assertTrue("El stock debe ser mayor o igual a cero", producto.getStock() >= 0);
    }

    /**
     * Test 6: Verifica formato de precio
     */
    @Test
    public void testPrecioValido() {
        producto.setPrecio(25000.00);
        assertEquals("El precio debe ser 25000.00", 25000.00, producto.getPrecio(), 0.01);
    }

    /**
     * Test 7: Verifica que se puedan asignar todos los campos
     */
    @Test
    public void testProductoCompleto() {
        producto.setId(1L);
        producto.setNombreProducto("Paracetamol");
        producto.setCategoria("Analgésico");
        producto.setStock(150);
        producto.setPrecio(12000.00);

        assertNotNull(producto.getId());
        assertNotNull(producto.getNombreProducto());
        assertNotNull(producto.getCategoria());
        assertTrue(producto.getStock() > 0);
        assertTrue(producto.getPrecio() > 0);
    }
}
