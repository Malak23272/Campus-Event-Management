package state;

import exception.DuplicateRegistrationException;
import exception.InvalidCancellationException;
import exception.InvalidStateTransitionException;
import exception.NotEligibleException;
import model.CampusEvent;
import model.Participant;
import model.Registration;
import observer.NotificationType;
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

        // Remove stale waitlist entry if participant was previously waitlisted before a policy change
        for (Registration r : e.getWaitlist()) {
            if (r.getParticipant().getId() == p.getId()) {
                e.removeFromWaitlist(r);
                break;
            }
        }

        e.addRegistration(p);
        e.publish(NotificationType.REGISTERED, p, p.getName() + " registered.");
        if (e.getAvailableSeats() == 0) {
            e.setState(new FullState());
            e.publish(NotificationType.EVENT_FULL, null, "Event is now FULL.");
        }
    }

    @Override
    public void cancelRegistration(CampusEvent e, Participant p) {
        boolean removed = e.removeRegistration(p);
        if (removed) {
            e.publish(NotificationType.CANCELLED, p, p.getName() + " cancelled their registration.");
            return;
        }
        for (Registration r : e.getWaitlist()) {
            if (r.getParticipant().getId() == p.getId()) {
                e.removeFromWaitlist(r);
                e.publish(NotificationType.CANCELLED, p, p.getName() + " left the waitlist.");
                return;
            }
        }
        throw new InvalidCancellationException(p.getName() + " is not registered for this event.");
    }

    @Override
   public void close(CampusEvent e) {
        e.setState(new ClosedState());
        e.publish(NotificationType.STATUS_CHANGED, null, "Event is now CLOSED.");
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
        return "OPEN";
    }
}