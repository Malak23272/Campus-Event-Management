package state;

import exception.DuplicateRegistrationException;
import exception.EventFullException;
import exception.InvalidCancellationException;
import exception.InvalidStateTransitionException;
import exception.NotEligibleException;
import model.CampusEvent;
import model.Participant;
import model.Registration;
import observer.NotificationType;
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
        e.publish(NotificationType.WAITLISTED, p, p.getName() + " joined the waitlist.");
    }

    @Override
    public void cancelRegistration(CampusEvent e, Participant p) {
        // A waitlisted person leaves the waitlist; no seat is freed
        for (Registration r : e.getWaitlist()) {
            if (r.getParticipant().getId() == p.getId()) {
                e.removeFromWaitlist(r);
                e.publish(NotificationType.CANCELLED, p, p.getName() + " left the waitlist.");
                return;
                }
           }
        boolean removed = e.removeRegistration(p);
        if (!removed) {
            throw new InvalidCancellationException(p.getName() + " is not registered for this event.");
        }

        e.publish(NotificationType.CANCELLED, p, p.getName() + " cancelled their registration.");
        // Try to promote the next person from the waitlist
        Registration next = e.getPolicy().selectNext(e.getWaitlist());
        if (next != null) {
            e.removeFromWaitlist(next);
            e.addRegistration(next.getParticipant());
            e.publish(NotificationType.PROMOTED, next.getParticipant(), next.getParticipant().getName() + " was promoted from the waitlist.");
            // Stays in FullState because the seat was immediately filled
        } else {
            e.setState(new OpenState());
            e.publish(NotificationType.REOPENED, null, "A seat is free; event is OPEN again.");
        }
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
        return "FULL";
    }

}