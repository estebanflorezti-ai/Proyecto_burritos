package umanizales.edu.co.burritos.model;

import lombok.Data;

@Data
public abstract class Burrito {
    protected String id;
    protected String nombre;
    protected String descripcion;
    protected double precioBase;
    protected Receta receta;
    
    public abstract double calcularCosto();
}
