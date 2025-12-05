package com.example.pharmaplus;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

/**
 * Actividad que muestra lista de alarmas
 * MODO OFFLINE: Datos hardcodeados para pruebas
 */
public class AlarmasActivity extends AppCompatActivity {

    private ListView lvAlarmas;
    private List<Alarma> listaAlarmas;
    private AlarmaAdapter adapter;

    // CAMBIAR ESTO PARA ACTIVAR/DESACTIVAR MODO OFFLINE
    private static final boolean MODO_OFFLINE = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alarmas);

        lvAlarmas = findViewById(R.id.lvAlarmas);
        listaAlarmas = new ArrayList<>();

        if (MODO_OFFLINE) {
            // Cargar datos de prueba directamente
            cargarDatosPrueba();
        } else {
            // Aquí iría tu código original con Volley
            // cargarAlarmasDesdeAPI();
        }
    }

    /**
     * Carga datos de prueba
     */
    private void cargarDatosPrueba() {
        listaAlarmas.clear();

        // Alarma 1: Stock Agotado - Ibuprofeno
        Alarma a1 = new Alarma();
        a1.setId(1L);
        a1.setTipo("stock-agotado");
        a1.setProductoId(1L);
        a1.setLeida(false);
        a1.setCompletada(false);
        listaAlarmas.add(a1);

        // Alarma 2: Stock Bajo - Amoxicilina
        Alarma a2 = new Alarma();
        a2.setId(2L);
        a2.setTipo("stock-bajo");
        a2.setProductoId(2L);
        a2.setLeida(false);
        a2.setCompletada(false);
        listaAlarmas.add(a2);

        // Alarma 3: Próximo a Vencer - Paracetamol
        Alarma a3 = new Alarma();
        a3.setId(3L);
        a3.setTipo("proximo-vencer");
        a3.setProductoId(3L);
        a3.setLeida(false);
        a3.setCompletada(false);
        listaAlarmas.add(a3);

        // Alarma 4: Contrato por Vencer - Proveedor
        Alarma a4 = new Alarma();
        a4.setId(4L);
        a4.setTipo("contrato-vencer");
        a4.setProductoId(null);
        a4.setLeida(false);
        a4.setCompletada(false);
        listaAlarmas.add(a4);

        // Alarma 5: Stock Bajo - Azitromicina (Ya leída)
        Alarma a5 = new Alarma();
        a5.setId(5L);
        a5.setTipo("stock-bajo");
        a5.setProductoId(7L);
        a5.setLeida(true);
        a5.setCompletada(false);
        listaAlarmas.add(a5);

        // Alarma 6: Próximo a Vencer - Acetaminofén
        Alarma a6 = new Alarma();
        a6.setId(6L);
        a6.setTipo("proximo-vencer");
        a6.setProductoId(6L);
        a6.setLeida(false);
        a6.setCompletada(false);
        listaAlarmas.add(a6);

        // Alarma 7: Stock Bajo - Omeprazol (Ya leída)
        Alarma a7 = new Alarma();
        a7.setId(7L);
        a7.setTipo("stock-bajo");
        a7.setProductoId(8L);
        a7.setLeida(true);
        a7.setCompletada(false);
        listaAlarmas.add(a7);

        // Configurar el adaptador
        adapter = new AlarmaAdapter(this, listaAlarmas);
        lvAlarmas.setAdapter(adapter);

        // Mensaje de confirmación
        int noLeidas = 0;
        for (Alarma a : listaAlarmas) {
            if (!a.isLeida()) noLeidas++;
        }

        Toast.makeText(this,
                "✓ " + listaAlarmas.size() + " alarmas (" + noLeidas + " no leídas) - Modo Offline",
                Toast.LENGTH_SHORT).show();
    }
}