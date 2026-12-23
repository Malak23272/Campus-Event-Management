package command;

import facade.EventManagementFacade;
import java.time.LocalDate;
import java.util.Objects;
import model.CampusEvent;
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
        this.receiver = Objects.requireNonNull(r, "Receiver facade cannot be null.");
        this.title = title;
        this.date = date;
        this.capacity = cap;
        this.policy = policy;
        this.createdEventId = -1;
    }

    @Override
    public void execute() {
        CampusEvent event = receiver.createEvent(title, date, capacity, policy);
        this.createdEventId = event.getId();
    }

    @Override
    public void undo() {
        if (createdEventId < 0) {
            throw new IllegalStateException("Cannot undo CreateEventCommand before execution.");
        }
        receiver.removeEvent(createdEventId);
        this.createdEventId = -1;
    }

    @Override
    public String description() {
        String policyName = (policy != null) ? policy.getName() : "none";
        String idSuffix = (createdEventId >= 0) ? " [ID: " + createdEventId + "]" : "";
        return "Create event '" + title + "' on " + date + " (capacity: " + capacity + ", policy: " + policyName + ")" + idSuffix;
    }
}
