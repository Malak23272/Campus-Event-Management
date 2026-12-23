package state;

import exception.InvalidStateTransitionException;
import model.CampusEvent;
import model.Participant;
import observer.NotificationType;
import policy.RegistrationPolicy;

public class DraftState implements EventState {
    @Override
    public void open(CampusEvent e) {
        e.setState(new OpenState());
        e.publish(NotificationType.STATUS_CHANGED, null, "Event is now OPEN.");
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
        e.publish(NotificationType.STATUS_CHANGED, null, "Event is now CANCELLED.");
    }

    @Override
    public void changePolicy(CampusEvent e, RegistrationPolicy p) {
        e.applyPolicy(p);
        e.publish(NotificationType.POLICY_CHANGED, null, "Policy changed to " + p.getName() + ".");
    }

    @Override
    public String getName() {
        return "DRAFT";
    }
}