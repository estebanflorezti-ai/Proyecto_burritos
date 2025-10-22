package umanizales.edu.co.burritos.model;

public enum UnidadMedida {
    GRAMOS("g"),
    KILOGRAMOS("kg"),
    LITROS("L"),
    MILILITROS("ml"),
    UNIDADES("unid"),
    PIEZAS("pz");

    private final String abreviatura;

    UnidadMedida(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public String getAbreviatura() {
        return abreviatura;
    }
}
