package exception;

public class DuplicateEntityException extends RegistrationException {
    private static final long serialVersionUID = 1L;

    public DuplicateEntityException(String msg) {
        super(msg);
    }
}
