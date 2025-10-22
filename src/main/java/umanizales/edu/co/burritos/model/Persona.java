package umanizales.edu.co.burritos.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class Persona {
    private String id;
    private String nombre;
    private String email;
    private String telefono;
}
