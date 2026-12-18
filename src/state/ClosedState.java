package state;

import exception.InvalidStateTransitionException;
import model.CampusEvent;
import model.Participant;
import policy.RegistrationPolicy;

public class ClosedState implements EventState {
    @Override
    public void open(CampusEvent e) {
        throw new InvalidStateTransitionException("Cannot open a CLOSED event.");
    }

    @Override
    public void register(CampusEvent e, Participant p) {
        throw new InvalidStateTransitionException("Cannot register for a CLOSED event.");
    }

    @Override
    public void cancelRegistration(CampusEvent e, Participant p) {
        throw new InvalidStateTransitionException("Cannot cancel registration for a CLOSED event.");
    }

    @Override
    public void close(CampusEvent e) {
        throw new InvalidStateTransitionException("Event is already CLOSED.");
    }

    @Override
    public void cancel(CampusEvent e) {
        throw new InvalidStateTransitionException("Cannot cancel a CLOSED event.");
    }

    @Override
    public void changePolicy(CampusEvent e, RegistrationPolicy p) {
        throw new InvalidStateTransitionException("Cannot change policy of a CLOSED event.");
    }

    @Override
    public String getName() {
        return "CLOSED";
    }
}
