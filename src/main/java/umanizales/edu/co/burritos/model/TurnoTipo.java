package umanizales.edu.co.burritos.model;

public enum TurnoTipo {
    MAÑANA("Turno de mañana", "06:00 - 14:00"),
    TARDE("Turno de tarde", "14:00 - 22:00"),
    NOCHE("Turno de noche", "22:00 - 06:00"),
    FIN_DE_SEMANA("Fin de semana", "08:00 - 20:00");

    private final String descripcion;
    private final String horario;

    TurnoTipo(String descripcion, String horario) {
        this.descripcion = descripcion;
        this.horario = horario;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getHorario() {
        return horario;
    }
}
