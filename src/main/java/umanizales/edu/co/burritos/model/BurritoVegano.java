package umanizales.edu.co.burritos.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class BurritoVegano extends Burrito {
    private boolean esGlutenFree;
    private String[] ingredientesVeganos;
    
    @Override
    public double calcularCosto() {
        // El costo base más un 15% de margen para opciones veganas
        return precioBase * 1.15;
    }
}
