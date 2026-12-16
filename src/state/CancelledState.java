package state;

import model.CampusEvent;
import model.Participant;
import policy.RegistrationPolicy;

public class CancelledState implements EventState {
    @Override
    public void open(CampusEvent e) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public void register(CampusEvent e, Participant p) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public void cancelRegistration(CampusEvent e, Participant p) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public void close(CampusEvent e) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public void cancel(CampusEvent e) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public void changePolicy(CampusEvent e, RegistrationPolicy p) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("TODO");
    }
}
