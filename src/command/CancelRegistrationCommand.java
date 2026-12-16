package command;

import facade.EventManagementFacade;

public class CancelRegistrationCommand implements Command {
    private EventManagementFacade receiver;
    private int participantId;
    private int eventId;

    public CancelRegistrationCommand(EventManagementFacade r, int participantId, int eventId) {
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
