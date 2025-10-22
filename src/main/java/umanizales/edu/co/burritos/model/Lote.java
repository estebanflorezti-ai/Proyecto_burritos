package umanizales.edu.co.burritos.model;

import lombok.Data;
import java.time.LocalDate;

@Data
public class Lote {
    private String id;
    private LocalDate fechaProduccion;
    private LocalDate fechaVencimiento;
    private int cantidadUnidades;
    private String numeroLote;
    private String estado; // DISPONIBLE, VENCIDO, AGOTADO
    private String ubicacionAlmacen;
}
