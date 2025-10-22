package umanizales.edu.co.burritos.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class BurritoCarne extends Burrito {
    private String tipoCarne;
    private boolean picante;
    
    @Override
    public double calcularCosto() {
        // El costo base más un 10% de margen
        return precioBase * 1.10;
    }
}
