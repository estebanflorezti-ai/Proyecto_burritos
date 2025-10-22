package umanizales.edu.co.burritos.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Supervisor extends Empleado {
    private String departamento;
    private int empleadosACargo;
}
