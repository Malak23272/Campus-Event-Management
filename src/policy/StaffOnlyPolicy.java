package policy;

import java.util.List;
import model.CampusEvent;
import model.Participant;
import model.Registration;

public class StaffOnlyPolicy implements RegistrationPolicy {
    @Override
    public boolean canRegister(Participant p, CampusEvent e) {
        return p.getRole() == model.ParticipantRole.STAFF;
    }

    @Override
    public boolean allowsWaitlist() {
        return false;
    }

    @Override
    public Registration selectNext(List<Registration> waitlist) {
        return null;
    }

    @Override
    public String getName() {
        return "Staff Only Policy";
    }
}
