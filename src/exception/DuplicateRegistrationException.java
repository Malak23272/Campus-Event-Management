package exception;

public class DuplicateRegistrationException extends RegistrationException {
    private static final long serialVersionUID = 1L;

    public DuplicateRegistrationException(String msg) {
        super(msg);
    }
}
