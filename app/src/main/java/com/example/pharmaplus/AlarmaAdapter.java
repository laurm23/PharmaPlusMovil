package com.example.pharmaplus;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;

/**
 * Adaptador para mostrar alarmas en ListView
 */
public class AlarmaAdapter extends ArrayAdapter<Alarma> {
    
    private Context context;
    private List<Alarma> alarmas;

    public AlarmaAdapter(Context context, List<Alarma> alarmas) {
        super(context, 0, alarmas);
        this.context = context;
        this.alarmas = alarmas;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Alarma alarma = alarmas.get(position);
        
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                .inflate(R.layout.item_alarma, parent, false);
        }
        
        TextView tvTipo = convertView.findViewById(R.id.tvTipoAlarma);
        TextView tvEstado = convertView.findViewById(R.id.tvEstadoAlarma);
        
        tvTipo.setText(alarma.getTipoFormateado());
        
        String estado = alarma.isLeida() ? "Leída" : "No leída";
        tvEstado.setText(estado);
        
        return convertView;
    }
}