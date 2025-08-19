package pe.gob.mef.siaf.common.exception;

public class EstadoRegistroNoExisteException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    
    public EstadoRegistroNoExisteException() {
        super();
    }
    
    public EstadoRegistroNoExisteException(String message) {
        super(message);
    }
    
    public EstadoRegistroNoExisteException(String message, Throwable cause) {
        super(message, cause);
    }
}
