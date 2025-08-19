package pe.gob.mef.siaf.common.enums;

public enum TipoRegistro {
    NUEVO("N"),
    REBAJA("R"),
    AMPLIACION("M"),
    ANULACION("A");

    private final String nombre;

    private TipoRegistro(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return this.nombre;
    }
}
