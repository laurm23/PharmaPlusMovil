package com.example.pharmaplus;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;

/**
 * Adaptador para mostrar productos en ListView
 */
public class ProductoAdapter extends ArrayAdapter<Producto> {
    
    private Context context;
    private List<Producto> productos;

    public ProductoAdapter(Context context, List<Producto> productos) {
        super(context, 0, productos);
        this.context = context;
        this.productos = productos;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Producto producto = productos.get(position);
        
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                .inflate(R.layout.item_producto, parent, false);
        }
        
        TextView tvNombre = convertView.findViewById(R.id.tvNombreProducto);
        TextView tvCategoria = convertView.findViewById(R.id.tvCategoria);
        TextView tvStock = convertView.findViewById(R.id.tvStock);
        TextView tvPrecio = convertView.findViewById(R.id.tvPrecio);
        
        tvNombre.setText(producto.getNombreProducto());
        tvCategoria.setText(producto.getCategoria());
        tvStock.setText("Stock: " + producto.getStock());
        tvPrecio.setText("$" + String.format("%.2f", producto.getPrecio()));
        
        return convertView;
    }
}