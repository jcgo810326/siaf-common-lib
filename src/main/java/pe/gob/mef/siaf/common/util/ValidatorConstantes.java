package pe.gob.mef.siaf.common.util;

public class ValidatorConstantes {
    public static final String MENSAJE_ANIO = "El año debe tener sólo digitos, mayor o igual que {min} y menor o igual que {max}";
    public static final String MENSAJE_MES = "El mes debe tener sólo digitos, mayor o igual que {min} y menor o igual que {max}";
    public static final String MENSAJE_TIPO_OPERACION_LETRAS = "El tipo de operación debe tener sólo letras";
    public static final String MENSAJE_TIPO_OPERACION_LENGTH = "El tipo de operación debe tener máximo dos letras";
    public static final String MENSAJE_FUENTE_FINANCIAMIENTO = "El rubro debe tener máximo dos caracteres";
    public static final String REGEXP_TIPO_OPERACION = "^[A-Z]$";
    public static final String REGEXP_FUENTE_FINANCIAMIENTO = "^\\d{2}$";

    private ValidatorConstantes() {
        // Utility class
    }
}
