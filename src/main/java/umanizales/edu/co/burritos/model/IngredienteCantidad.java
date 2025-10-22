package umanizales.edu.co.burritos.model;

public record IngredienteCantidad(Ingrediente ingrediente, double cantidad, UnidadMedida unidad) {
    // Este record ya tiene automáticamente:
    // - Constructor con parámetros
    // - Getters
    // - equals(), hashCode() y toString()
}
