package pe.gob.mef.siaf.common.exception;

public class EstadoEnvioNoExisteException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    
    public EstadoEnvioNoExisteException() {
        super();
    }
    
    public EstadoEnvioNoExisteException(String message) {
        super(message);
    }
    
    public EstadoEnvioNoExisteException(String message, Throwable cause) {
        super(message, cause);
    }
}
