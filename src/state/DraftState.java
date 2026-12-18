package state;

import exception.InvalidStateTransitionException;
import model.CampusEvent;
import model.Participant;
import policy.RegistrationPolicy;

public class DraftState implements EventState {
    @Override
    public void open(CampusEvent e) {
        e.setState(new OpenState());
    }

    @Override
    public void register(CampusEvent e, Participant p) {
        throw new InvalidStateTransitionException("Cannot register while event is in DRAFT state.");
    }

    @Override
    public void cancelRegistration(CampusEvent e, Participant p) {
       throw new InvalidStateTransitionException("Cannot cancel registration while event is in DRAFT state.");
    }
    @Override
    public void close(CampusEvent e) {
        throw new InvalidStateTransitionException("Cannot close an event that is still in DRAFT state.");
    }

    @Override
    public void cancel(CampusEvent e) {
        e.setState(new CancelledState());
    }

    @Override
    public void changePolicy(CampusEvent e, RegistrationPolicy p) {
        e.applyPolicy(p);
    }

    @Override
    public String getName() {
        return "DRAFT";
    }
}