package policy;

import java.util.List;
import model.CampusEvent;
import model.Participant;
import model.Registration;
import model.ParticipantRole;

public class StudentOnlyPolicy implements RegistrationPolicy {
    @Override
    public boolean canRegister(Participant p, CampusEvent e) {
        return p.getRole() == ParticipantRole.STUDENT;
    }

    @Override
    public boolean allowsWaitlist() {
        return false;
    }

    @Override
    public Registration selectNext(List<Registration> waitlist) {
        return null; //no waitlist allowed
    }

    @Override
    public String getName() {
        return "Student Only Policy";
    }
}
