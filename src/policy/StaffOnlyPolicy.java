package policy;

import java.util.List;
import model.CampusEvent;
import model.Participant;
import model.Registration;
import model.ParticipantRole;

public class StaffOnlyPolicy implements RegistrationPolicy {
    @Override
    public boolean canRegister(Participant p, CampusEvent e) {
        return p.getRole() == ParticipantRole.STAFF;
    }

    @Override
    public boolean allowsWaitlist() {
        return true;
    }

    @Override
    public Registration selectNext(List<Registration> waitlist) {
        if (waitlist == null || waitlist.isEmpty()) {
            return null;
        }
        for (Registration r : waitlist) { //FIFO
            if (r.getParticipant().getRole() == ParticipantRole.STAFF) {
                return r;
                }
            }
        return null;
    }

    @Override
    public String getName() {
        return "Staff Only Policy";
    }
}
