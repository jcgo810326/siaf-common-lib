package pe.gob.mef.siaf.common.enums;

public enum Ciclo {
    GASTO("G"),
    INGRESO("I");

    private final String nombre;

    private Ciclo(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return this.nombre;
    }
}
