package pe.gob.mef.siaf.common.exception;

public class CicloNoExisteException extends RuntimeException {
    private static final long serialVersionUID = -1643414988610183486L;
    
    public CicloNoExisteException() {
        super();
    }
    
    public CicloNoExisteException(String message) {
        super(message);
    }
    
    public CicloNoExisteException(String message, Throwable cause) {
        super(message, cause);
    }
}
