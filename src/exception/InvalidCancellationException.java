package exception;

public class InvalidCancellationException extends RegistrationException {
    private static final long serialVersionUID = 1L;

    public InvalidCancellationException(String msg) {
        super(msg);
    }
}
