package command;

import facade.EventManagementFacade;

public class RegisterCommand implements Command {
    private EventManagementFacade receiver;
    private int participantId;
    private int eventId;

    public RegisterCommand(EventManagementFacade r, int participantId, int eventId) {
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
