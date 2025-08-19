package pe.gob.mef.siaf.common.enums;

public enum EstadoRegistro {
    PENDIENTE("P"),
    APROBADO("A"),
    RECHAZADO("R"),
    VERIFICACION("V"),
    DESCARTE("D");

    private final String nombre;

    private EstadoRegistro(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return this.nombre;
    }
}
