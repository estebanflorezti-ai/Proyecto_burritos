package umanizales.edu.co.burritos.model;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrdenProduccion {
    private String id;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private Burrito burrito;
    private int cantidadSolicitada;
    private int cantidadProducida;
    private String estado; // PENDIENTE, EN_PROCESO, COMPLETADA, CANCELADA
    private List<Lote> lotes;
    private Empleado supervisor;
    private String notas;
}
