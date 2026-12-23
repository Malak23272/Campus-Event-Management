package policy;

import java.util.List;
import model.CampusEvent;
import model.Participant;
import model.ParticipantRole;
import model.Registration;

public class StaffPriorityPolicy implements RegistrationPolicy {
    @Override
    public boolean canRegister(Participant p, CampusEvent e) {
        return true; // everyone is eligible; staff get priority in selectNext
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
        for (int i = 0; i < waitlist.size(); i++) {
            Registration reg = waitlist.get(i);
            if (reg.getParticipant().getRole() == ParticipantRole.STAFF) {
                return reg;
            }
        }
        //if no staff waiting, return the earliest student
        return waitlist.get(0);
    }
    @Override
    public String getName() {
        return "Staff Priority Policy";
    }
}
