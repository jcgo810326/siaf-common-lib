package pe.gob.mef.siaf.common.exception;

public class TipoCertificacionNoExisteException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    
    public TipoCertificacionNoExisteException() {
        super();
    }
    
    public TipoCertificacionNoExisteException(String message) {
        super(message);
    }
    
    public TipoCertificacionNoExisteException(String message, Throwable cause) {
        super(message, cause);
    }
}
