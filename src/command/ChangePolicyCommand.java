package command;

import facade.EventManagementFacade;
import java.util.Objects;
import policy.RegistrationPolicy;

public class ChangePolicyCommand implements Command {
    private EventManagementFacade receiver;
    private int eventId;
    private RegistrationPolicy newPolicy;
    private RegistrationPolicy previousPolicy;

    public ChangePolicyCommand(EventManagementFacade r, int eventId, RegistrationPolicy newPolicy) {
        this.receiver = Objects.requireNonNull(r, "Receiver facade cannot be null.");
        this.eventId = eventId;
        this.newPolicy = Objects.requireNonNull(newPolicy, "New policy cannot be null.");
    }

    @Override
    public void execute() {
        this.previousPolicy = receiver.changePolicy(eventId, newPolicy);
    }

    @Override
    public void undo() {
        if (previousPolicy == null) {
            throw new IllegalStateException("Cannot undo ChangePolicyCommand: no previous policy recorded.");
        }
        receiver.changePolicy(eventId, previousPolicy);
    }

    @Override
    public String description() {
        return "Change policy for event " + eventId + " to " + newPolicy.getName();
    }
}
