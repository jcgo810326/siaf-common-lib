package pe.gob.mef.siaf.common.exception;

public class EstadoNoExisteException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    
    public EstadoNoExisteException() {
        super();
    }
    
    public EstadoNoExisteException(String message) {
        super(message);
    }
    
    public EstadoNoExisteException(String message, Throwable cause) {
        super(message, cause);
    }
}
