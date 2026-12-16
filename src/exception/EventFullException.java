package exception;

public class EventFullException extends RegistrationException {
    private static final long serialVersionUID = 1L;

    public EventFullException(String msg) {
        super(msg);
    }
}
