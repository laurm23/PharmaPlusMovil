package com.example.pharmaplus;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Dashboard principal
 * Muestra opciones de navegación
 */
public class DashboardActivity extends AppCompatActivity {

    private TextView tvBienvenida;
    private Button btnProductos, btnAlarmas, btnCerrarSesion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        inicializarVistas();
        
        String email = getIntent().getStringExtra("email");
        tvBienvenida.setText("Bienvenido: " + email);

        btnProductos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, ProductosActivity.class);
                startActivity(intent);
            }
        });

        btnAlarmas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, AlarmasActivity.class);
                startActivity(intent);
            }
        });

        btnCerrarSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void inicializarVistas() {
        tvBienvenida = findViewById(R.id.tvBienvenida);
        btnProductos = findViewById(R.id.btnProductos);
        btnAlarmas = findViewById(R.id.btnAlarmas);
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion);
    }
}