package facade;

import java.time.LocalDate;
import java.util.List;
import model.CampusEvent;
import model.Participant;
import model.ParticipantRole;
import observer.AuditLogger;
import observer.EventPublisher;
import policy.RegistrationPolicy;
import repository.EventRepository;
import repository.ParticipantRepository;

public class EventManagementFacade {
    private EventRepository eventRepo;
    private ParticipantRepository participantRepo;
    private EventPublisher publisher;
    private AuditLogger auditLogger;

    public EventManagementFacade(EventRepository er, ParticipantRepository pr,
                                 EventPublisher pub, AuditLogger log) {
        throw new UnsupportedOperationException("TODO");
    }

    public CampusEvent createEvent(String title, LocalDate date, int cap, RegistrationPolicy policy) {
        throw new UnsupportedOperationException("TODO");
    }

    public void removeEvent(int eventId) {
        throw new UnsupportedOperationException("TODO");
    }

    public void openEvent(int eventId) {
        throw new UnsupportedOperationException("TODO");
    }

    public void closeEvent(int eventId) {
        throw new UnsupportedOperationException("TODO");
    }

    public void cancelEvent(int eventId) {
        throw new UnsupportedOperationException("TODO");
    }

    public Participant addParticipant(int id, String name, ParticipantRole role) {
        throw new UnsupportedOperationException("TODO");
    }

    public void registerParticipant(int pid, int eid) {
        throw new UnsupportedOperationException("TODO");
    }

    public void cancelRegistration(int pid, int eid) {
        throw new UnsupportedOperationException("TODO");
    }

    public RegistrationPolicy changePolicy(int eid, RegistrationPolicy policy) {
        throw new UnsupportedOperationException("TODO");
    }

    public List<CampusEvent> listEvents() {
        throw new UnsupportedOperationException("TODO");
    }

    public List<CampusEvent> searchEvents(String kw) {
        throw new UnsupportedOperationException("TODO");
    }

    public List<Participant> listParticipants() {
        throw new UnsupportedOperationException("TODO");
    }

    public CampusEvent getEvent(int eventId) {
        throw new UnsupportedOperationException("TODO");
    }

    public List<String> getAuditLog() {
        throw new UnsupportedOperationException("TODO");
    }

    public List<String> getAuditLog(int eventId) {
        throw new UnsupportedOperationException("TODO");
    }

    public List<String> getParticipantNotifications(int pid) {
        throw new UnsupportedOperationException("TODO");
    }

    private CampusEvent findEventOrThrow(int id) {
        throw new UnsupportedOperationException("TODO");
    }

    private Participant findParticipantOrThrow(int id) {
        throw new UnsupportedOperationException("TODO");
    }
}
