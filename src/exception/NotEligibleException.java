package exception;

public class NotEligibleException extends RegistrationException {
    private static final long serialVersionUID = 1L;

    public NotEligibleException(String msg) {
        super(msg);
    }
}
