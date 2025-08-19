package pe.gob.mef.siaf.common.enums;

public enum Fase {
    COMPROMISO("C"),
    DEVENGADO("D"),
    GIRADO("G");

    private final String nombre;

    private Fase(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return this.nombre;
    }
}
