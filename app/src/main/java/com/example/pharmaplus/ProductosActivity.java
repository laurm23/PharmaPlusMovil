package com.example.pharmaplus;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

/**
 * Actividad que muestra lista de productos
 * MODO OFFLINE: Datos hardcodeados para pruebas
 */
public class ProductosActivity extends AppCompatActivity {

    private ListView lvProductos;
    private List<Producto> listaProductos;
    private ProductoAdapter adapter;

    // CAMBIAR ESTO PARA ACTIVAR/DESACTIVAR MODO OFFLINE
    private static final boolean MODO_OFFLINE = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_productos);

        lvProductos = findViewById(R.id.lvProductos);
        listaProductos = new ArrayList<>();

        if (MODO_OFFLINE) {
            // Cargar datos de prueba directamente
            cargarDatosPrueba();
        } else {
            // Aquí iría tu código original con Volley
            // cargarProductosDesdeAPI();
        }
    }

    /**
     * Carga datos de prueba
     */
    private void cargarDatosPrueba() {
        listaProductos.clear();

        // Producto 1: Stock Agotado
        Producto p1 = new Producto();
        p1.setId(1L);
        p1.setNombreProducto("Ibuprofeno 400mg");
        p1.setCategoria("Analgésico");
        p1.setStock(0);
        p1.setPrecio(25000);
        listaProductos.add(p1);

        // Producto 2: Stock Bajo
        Producto p2 = new Producto();
        p2.setId(2L);
        p2.setNombreProducto("Amoxicilina 500mg");
        p2.setCategoria("Antibiótico");
        p2.setStock(30);
        p2.setPrecio(18500);
        listaProductos.add(p2);

        // Producto 3: Stock Normal
        Producto p3 = new Producto();
        p3.setId(3L);
        p3.setNombreProducto("Paracetamol 500mg");
        p3.setCategoria("Analgésico");
        p3.setStock(180);
        p3.setPrecio(12000);
        listaProductos.add(p3);

        // Producto 4: Antihistamínico
        Producto p4 = new Producto();
        p4.setId(4L);
        p4.setNombreProducto("Loratadina 10mg");
        p4.setCategoria("Antihistamínico");
        p4.setStock(150);
        p4.setPrecio(8500);
        listaProductos.add(p4);

        // Producto 5: Suplemento
        Producto p5 = new Producto();
        p5.setId(5L);
        p5.setNombreProducto("Vitamina C 1000mg");
        p5.setCategoria("Suplemento");
        p5.setStock(200);
        p5.setPrecio(15000);
        listaProductos.add(p5);

        // Producto 6: Otro analgésico
        Producto p6 = new Producto();
        p6.setId(6L);
        p6.setNombreProducto("Acetaminofén 500mg");
        p6.setCategoria("Analgésico");
        p6.setStock(95);
        p6.setPrecio(9800);
        listaProductos.add(p6);

        // Producto 7: Antibiótico
        Producto p7 = new Producto();
        p7.setId(7L);
        p7.setNombreProducto("Azitromicina 500mg");
        p7.setCategoria("Antibiótico");
        p7.setStock(65);
        p7.setPrecio(35000);
        listaProductos.add(p7);

        // Producto 8: Digestivo
        Producto p8 = new Producto();
        p8.setId(8L);
        p8.setNombreProducto("Omeprazol 20mg");
        p8.setCategoria("Digestivo");
        p8.setStock(120);
        p8.setPrecio(16500);
        listaProductos.add(p8);

        // Configurar el adaptador
        adapter = new ProductoAdapter(this, listaProductos);
        lvProductos.setAdapter(adapter);

        // Mensaje de confirmación
        Toast.makeText(this,
                "✓ " + listaProductos.size() + " productos cargados (Modo Offline)",
                Toast.LENGTH_SHORT).show();
    }
}