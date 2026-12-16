package exception;

public class EntityNotFoundException extends RegistrationException {
    private static final long serialVersionUID = 1L;

    public EntityNotFoundException(String msg) {
        super(msg);
    }
}
