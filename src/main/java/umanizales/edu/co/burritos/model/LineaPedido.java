package umanizales.edu.co.burritos.model;

import lombok.Data;

@Data
public class LineaPedido {
    private String id;
    private Burrito burrito;
    private int cantidad;
    private double precioUnitario;
    private double subtotal;
    
    public double calcularSubtotal() {
        this.subtotal = cantidad * precioUnitario;
        return this.subtotal;
    }
}
