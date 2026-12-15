/** Signals that a data file does not contain a well-formed matrix. */
public class InvalidMatrixException extends Exception {

    public InvalidMatrixException(String message) {
        super(message);
    }

    public InvalidMatrixException(String message, Throwable cause) {
        super(message, cause);
    }
}
