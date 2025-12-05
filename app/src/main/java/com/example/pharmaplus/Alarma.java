package com.example.pharmaplus;

/**
 * Modelo Alarma
 * Representa una alarma del sistema
 */
public class Alarma {
    private Long id;
    private String tipo;
    private Long productoId;
    private boolean leida;
    private boolean completada;

    public Alarma() {}

    public Long getId() { 
        return id; 
    }
    
    public void setId(Long id) { 
        this.id = id; 
    }

    public String getTipo() { 
        return tipo; 
    }
    
    public void setTipo(String tipo) { 
        this.tipo = tipo; 
    }

    public Long getProductoId() { 
        return productoId; 
    }
    
    public void setProductoId(Long productoId) { 
        this.productoId = productoId; 
    }

    public boolean isLeida() { 
        return leida; 
    }
    
    public void setLeida(boolean leida) { 
        this.leida = leida; 
    }

    public boolean isCompletada() { 
        return completada; 
    }
    
    public void setCompletada(boolean completada) { 
        this.completada = completada; 
    }
    
    /**
     * Retorna el tipo de alarma formateado para mostrar
     */
    public String getTipoFormateado() {
        switch (tipo) {
            case "stock-agotado":
                return "Stock Agotado";
            case "stock-bajo":
                return "Stock Bajo";
            case "proximo-vencer":
                return "Próximo a Vencer";
            case "contrato-vencer":
                return "Contrato por Vencer";
            default:
                return tipo;
        }
    }
}