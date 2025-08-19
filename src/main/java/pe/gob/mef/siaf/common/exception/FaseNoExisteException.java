package pe.gob.mef.siaf.common.exception;

public class FaseNoExisteException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    
    public FaseNoExisteException() {
        super();
    }
    
    public FaseNoExisteException(String message) {
        super(message);
    }
    
    public FaseNoExisteException(String message, Throwable cause) {
        super(message, cause);
    }
}
