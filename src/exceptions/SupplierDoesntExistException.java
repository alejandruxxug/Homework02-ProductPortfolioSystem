package exceptions;

public class SupplierDoesntExistException extends RuntimeException {
    public SupplierDoesntExistException(String message) {
        super(message);
    }
}
