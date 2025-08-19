package pe.gob.mef.siaf.common.exception;

public class TipoRegistroNoExisteException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    
    public TipoRegistroNoExisteException() {
        super();
    }
    
    public TipoRegistroNoExisteException(String message) {
        super(message);
    }
    
    public TipoRegistroNoExisteException(String message, Throwable cause) {
        super(message, cause);
    }
}
