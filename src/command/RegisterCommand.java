package command;

import facade.EventManagementFacade;
import java.util.Objects;

public class RegisterCommand implements Command {
    private EventManagementFacade receiver;
    private int participantId;
    private int eventId;

    public RegisterCommand(EventManagementFacade r, int participantId, int eventId) {
        this.receiver = Objects.requireNonNull(r, "Receiver facade cannot be null.");
        this.participantId = participantId;
        this.eventId = eventId;
    }

    @Override
    public void execute() {
        receiver.registerParticipant(participantId, eventId);
    }

    @Override
    public void undo() {
        receiver.cancelRegistration(participantId, eventId);
    }

    @Override
    public String description() {
        return "Register participant " + participantId + " for event " + eventId;
    }
}
