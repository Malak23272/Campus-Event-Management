package state;

import exception.DuplicateRegistrationException;
import exception.InvalidCancellationException;
import exception.InvalidStateTransitionException;
import exception.NotEligibleException;
import model.CampusEvent;
import model.Participant;
import policy.RegistrationPolicy;

public class OpenState implements EventState {
    @Override
    public void open(CampusEvent e) {
        throw new InvalidStateTransitionException("Event is already OPEN.");
    }

    @Override
    public void register(CampusEvent e, Participant p) {
        if (e.isRegistered(p)) {
            throw new DuplicateRegistrationException(p.getName() + " is already registered.");
        }
        if (!e.getPolicy().canRegister(p, e)) {
            throw new NotEligibleException(p.getName() + " is not eligible under " + e.getPolicy().getName());
        }

        e.addRegistration(p);

        if (e.getAvailableSeats() == 0) {
            e.setState(new FullState());
        }
    }

    @Override
    public void cancelRegistration(CampusEvent e, Participant p) {
        boolean removed = e.removeRegistration(p);
        if (!removed) {
            throw new InvalidCancellationException(p.getName() + " is not registered for this event.");
        }
    }

    @Override
   public void close(CampusEvent e) {
        e.setState(new ClosedState());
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
        return "OPEN";
    }
}