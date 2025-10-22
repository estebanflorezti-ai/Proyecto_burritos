package umanizales.edu.co.burritos.model;

public enum EstadoPedido {
    RECIBIDO("Recibido"),
    EN_PROCESO("En proceso"),
    LISTO_PARA_ENTREGA("Listo para entrega"),
    EN_CAMINO("En camino"),
    ENTREGADO("Entregado"),
    CANCELADO("Cancelado"),
    RECHAZADO("Rechazado");

    private final String descripcion;

    EstadoPedido(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
