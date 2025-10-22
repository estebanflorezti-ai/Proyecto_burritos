package umanizales.edu.co.burritos.model;

import lombok.Data;

@Data
public class Ingrediente {
    private String id;
    private String nombre;
    private String descripcion;
    private UnidadMedida unidadBase;
    private double stockActual;
    private double stockMinimo;
    private boolean perecedero;
    private String proveedor;
}
