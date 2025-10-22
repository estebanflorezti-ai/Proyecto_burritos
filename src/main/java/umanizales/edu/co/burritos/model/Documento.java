package umanizales.edu.co.burritos.model;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public abstract class Documento {
    private String numeroDocumento;
    private LocalDateTime fechaEmision;
    private String estado;
    private String descripcion;
}
