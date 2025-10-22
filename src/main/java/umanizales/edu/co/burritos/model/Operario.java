package umanizales.edu.co.burritos.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Operario extends Empleado {
    private String areaTrabajo;
    private String habilidades;
}
