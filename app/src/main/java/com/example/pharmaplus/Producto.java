package com.example.pharmaplus;

/**
 * Modelo Producto
 * Representa un producto farmacéutico
 */
public class Producto {
    private Long id;
    private String nombreProducto;
    private String categoria;
    private int stock;
    private double precio;

    public Producto() {}

    public Long getId() { 
        return id; 
    }
    
    public void setId(Long id) { 
        this.id = id; 
    }

    public String getNombreProducto() { 
        return nombreProducto; 
    }
    
    public void setNombreProducto(String nombreProducto) { 
        this.nombreProducto = nombreProducto; 
    }

    public String getCategoria() { 
        return categoria; 
    }
    
    public void setCategoria(String categoria) { 
        this.categoria = categoria; 
    }

    public int getStock() { 
        return stock; 
    }
    
    public void setStock(int stock) { 
        this.stock = stock; 
    }

    public double getPrecio() { 
        return precio; 
    }
    
    public void setPrecio(double precio) { 
        this.precio = precio; 
    }
}