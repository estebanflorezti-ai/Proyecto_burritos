package umanizales.edu.co.burritos.model;

import lombok.Data;
import java.time.LocalTime;

@Data
public class Turno {
    private String id;
    private String diaSemana;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private TurnoTipo tipoTurno;
    private Empleado empleado;
}
