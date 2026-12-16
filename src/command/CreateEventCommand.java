package command;

import facade.EventManagementFacade;
import java.time.LocalDate;
import policy.RegistrationPolicy;

public class CreateEventCommand implements Command {
    private EventManagementFacade receiver;
    private String title;
    private LocalDate date;
    private int capacity;
    private RegistrationPolicy policy;
    private int createdEventId;

    public CreateEventCommand(EventManagementFacade r, String title, LocalDate date,
                              int cap, RegistrationPolicy policy) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public void execute() {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public void undo() {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public String description() {
        throw new UnsupportedOperationException("TODO");
    }
}
