package command;

import facade.EventManagementFacade;
import java.util.Objects;

public class CancelRegistrationCommand implements Command {
    private EventManagementFacade receiver;
    private int participantId;
    private int eventId;

    public CancelRegistrationCommand(EventManagementFacade r, int participantId, int eventId) {
        this.receiver = Objects.requireNonNull(r, "Receiver facade cannot be null.");
        this.participantId = participantId;
        this.eventId = eventId;
    }

    @Override
    public void execute() {
        receiver.cancelRegistration(participantId, eventId);
    }

    @Override
    public void undo() {
        receiver.registerParticipant(participantId, eventId);
    }

    @Override
    public String description() {
        return "Cancel registration of participant " + participantId + " for event " + eventId;
    }
}
