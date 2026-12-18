package state;

import exception.DuplicateRegistrationException;
import exception.EventFullException;
import exception.InvalidCancellationException;
import exception.InvalidStateTransitionException;
import exception.NotEligibleException;
import model.CampusEvent;
import model.Participant;
import model.Registration;
import policy.RegistrationPolicy;

public class FullState implements EventState {
   @Override
    public void open(CampusEvent e) {
        throw new InvalidStateTransitionException("Cannot open a FULL event.");
    }

    @Override
    public void register(CampusEvent e, Participant p) {
        if (e.isRegistered(p) || e.isWaitlisted(p)) {
            throw new DuplicateRegistrationException(p.getName() + " is already registered or waitlisted.");
        }
        if (!e.getPolicy().canRegister(p, e)) {
            throw new NotEligibleException(p.getName() + " is not eligible under " + e.getPolicy().getName());
        }
        if (!e.getPolicy().allowsWaitlist()) {
            throw new EventFullException("Event is full and " + e.getPolicy().getName() + " does not allow a waitlist.");
        }

        e.addToWaitlist(p);
    }

    @Override
    public void cancelRegistration(CampusEvent e, Participant p) {
        boolean removed = e.removeRegistration(p);
        if (!removed) {
            throw new InvalidCancellationException(p.getName() + " is not registered for this event.");
        }

        // Try to promote the next person from the waitlist
        Registration next = e.getPolicy().selectNext(e.getWaitlist());
        if (next != null) {
            e.removeFromWaitlist(next);
            e.addRegistration(next.getParticipant());
            // Stays in FullState because the seat was immediately filled
        } else {
            e.setState(new OpenState());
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
        return "FULL";
    }

}