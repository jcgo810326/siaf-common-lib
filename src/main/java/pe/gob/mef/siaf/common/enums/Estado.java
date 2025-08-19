package pe.gob.mef.siaf.common.enums;

public enum Estado {
    ACTIVO("A"),
    INACTIVO("I");

    private final String nombre;

    private Estado(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return this.nombre;
    }
}
