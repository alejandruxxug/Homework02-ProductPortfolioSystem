package exceptions;

public class SupplierDoesntExist extends RuntimeException {
    public SupplierDoesntExist(String message) {
        super(message);
    }
}
