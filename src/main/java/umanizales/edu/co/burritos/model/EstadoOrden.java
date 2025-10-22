package umanizales.edu.co.burritos.model;

public enum EstadoOrden {
    PENDIENTE("Pendiente"),
    EN_PROCESO("En proceso"),
    PAUSADA("Pausada"),
    COMPLETADA("Completada"),
    CANCELADA("Cancelada"),
    RETRASADA("Retrasada");

    private final String descripcion;

    EstadoOrden(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
