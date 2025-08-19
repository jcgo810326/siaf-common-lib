package pe.gob.mef.siaf.common.enums;

public enum EstadoEnvio {
    PENDIENTE("P"),
    APROBADO("A"),
    RECHAZADO("R"),
    TRANSMITIDO("T");

    private final String nombre;

    private EstadoEnvio(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return this.nombre;
    }
}
