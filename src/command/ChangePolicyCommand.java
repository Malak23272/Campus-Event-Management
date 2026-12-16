package command;

import facade.EventManagementFacade;
import policy.RegistrationPolicy;

public class ChangePolicyCommand implements Command {
    private EventManagementFacade receiver;
    private int eventId;
    private RegistrationPolicy newPolicy;
    private RegistrationPolicy previousPolicy;

    public ChangePolicyCommand(EventManagementFacade r, int eventId, RegistrationPolicy newPolicy) {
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
