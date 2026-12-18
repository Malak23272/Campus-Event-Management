package state;

import exception.InvalidStateTransitionException;
import model.CampusEvent;
import model.Participant;
import policy.RegistrationPolicy;

public class CancelledState implements EventState {
    @Override
    public void open(CampusEvent e) {
        throw new InvalidStateTransitionException("Cannot open a CANCELLED event.");
    }

    @Override
    public void register(CampusEvent e, Participant p) {
        throw new InvalidStateTransitionException("Cannot register for a CANCELLED event.");
    }

    @Override
    public void cancelRegistration(CampusEvent e, Participant p) {
        throw new InvalidStateTransitionException("Cannot cancel registration for a CANCELLED event.");
    }

    @Override
    public void close(CampusEvent e) {
        throw new InvalidStateTransitionException("Cannot close a CANCELLED event.");
    }

    @Override
    public void cancel(CampusEvent e) {
        throw new InvalidStateTransitionException("Event is already CANCELLED.");
    }

    @Override
    public void changePolicy(CampusEvent e, RegistrationPolicy p) {
        throw new InvalidStateTransitionException("Cannot change policy of a CANCELLED event.");
    }

    @Override
    public String getName() {
        return "CANCELLED";
    }
}
