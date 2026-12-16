package policy;

import java.util.List;
import model.CampusEvent;
import model.Participant;
import model.Registration;

public interface RegistrationPolicy {
    boolean canRegister(Participant p, CampusEvent e);
    boolean allowsWaitlist();
    Registration selectNext(List<Registration> waitlist);
    String getName();
}
