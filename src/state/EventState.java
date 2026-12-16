package state;

import model.CampusEvent;
import model.Participant;
import policy.RegistrationPolicy;

public interface EventState {
    void open(CampusEvent e);
    void register(CampusEvent e, Participant p);
    void cancelRegistration(CampusEvent e, Participant p);
    void close(CampusEvent e);
    void cancel(CampusEvent e);
    void changePolicy(CampusEvent e, RegistrationPolicy p);
    String getName();
}
