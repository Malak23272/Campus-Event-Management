package exception;

public class InvalidStateTransitionException extends RegistrationException {
    private static final long serialVersionUID = 1L;

    public InvalidStateTransitionException(String msg) {
        super(msg);
    }
}
