package policy;

import java.util.List;
import model.CampusEvent;
import model.Participant;
import model.Registration;

public class StaffPriorityPolicy implements RegistrationPolicy {
    @Override
    public boolean canRegister(Participant p, CampusEvent e) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public boolean allowsWaitlist() {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public Registration selectNext(List<Registration> waitlist) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("TODO");
    }
}
