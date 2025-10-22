package umanizales.edu.co.burritos.model;

import lombok.Data;
import java.util.List;

@Data
public class Receta {
    private String id;
    private String nombre;
    private String descripcion;
    private List<IngredienteCantidad> ingredientes;
    private String instrucciones;
    private int tiempoPreparacion; // en minutos
}
