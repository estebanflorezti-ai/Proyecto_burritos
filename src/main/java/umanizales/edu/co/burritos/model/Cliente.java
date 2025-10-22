package umanizales.edu.co.burritos.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Cliente extends Persona {
    private String direccion;
    private String nit;
}
