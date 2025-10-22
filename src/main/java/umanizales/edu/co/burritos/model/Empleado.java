package umanizales.edu.co.burritos.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public abstract class Empleado extends Persona {
    private String codigoEmpleado;
    private double salario;
    private String fechaIngreso;
}
