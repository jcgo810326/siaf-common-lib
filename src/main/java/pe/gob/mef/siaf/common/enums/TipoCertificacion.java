package pe.gob.mef.siaf.common.enums;

public enum TipoCertificacion {
    SEACE(1),
    PERU_COMPRAS(29),
    OTRAS(9);

    private final Integer valor;

    private TipoCertificacion(Integer valor) {
        this.valor = valor;
    }

    public Integer getValor() {
        return this.valor;
    }
}
