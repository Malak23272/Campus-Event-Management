package facade;

import exception.EntityNotFoundException;
import exception.RegistrationException;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import model.CampusEvent;
import model.Participant;
import model.ParticipantRole;
import model.Staff;
import model.Student;
import observer.AuditLogger;
import observer.EventNotification;
import observer.EventPublisher;
import observer.NotificationType;
import policy.RegistrationPolicy;
import repository.EventRepository;
import repository.ParticipantRepository;

/**
 * Facade pattern & Command Receiver: provides a single, cohesive entry point over
 * the repositories, domain events, states, policies, and observers.
 */
public class EventManagementFacade {
    private final EventRepository eventRepo;
    private final ParticipantRepository participantRepo;
    private final EventPublisher publisher;
    private final AuditLogger auditLogger;

    public EventManagementFacade(EventRepository eventRepo,
                                 ParticipantRepository participantRepo,
                                 EventPublisher publisher,
                                 AuditLogger auditLogger) {
        this.eventRepo = Objects.requireNonNull(eventRepo, "EventRepository must not be null.");
        this.participantRepo = Objects.requireNonNull(participantRepo, "ParticipantRepository must not be null.");
        this.publisher = Objects.requireNonNull(publisher, "EventPublisher must not be null.");
        this.auditLogger = Objects.requireNonNull(auditLogger, "AuditLogger must not be null.");
    }

    public CampusEvent createEvent(String title, LocalDate date, int capacity, RegistrationPolicy policy) {
        if (title == null || title.trim().isEmpty()) {
            throw new RegistrationException("Event title must not be blank.");
        }
        if (date == null) {
            throw new RegistrationException("Event date must not be null.");
        }
        if (capacity <= 0) {
            throw new RegistrationException("Event capacity must be greater than zero.");
        }
        if (policy == null) {
            throw new RegistrationException("Registration policy must not be null.");
        }
        int id = eventRepo.nextId();
        CampusEvent event = new CampusEvent(id, title, date, capacity, policy, publisher);
        eventRepo.add(event);
        publisher.publish(new EventNotification(
                NotificationType.STATUS_CHANGED,
                event.getId(),
                null,
                event.getAvailableSeats(),
                "Created event '" + event.getTitle() + "' (capacity=" + capacity
                        + ", policy=" + policy.getName() + ", status=DRAFT)."));
        return event;
    }

    public void removeEvent(int eventId) {
        CampusEvent existing = findEventOrThrow(eventId);
        eventRepo.remove(eventId);
        publisher.publish(new EventNotification(
                NotificationType.STATUS_CHANGED,
                eventId,
                null,
                0,
                "Removed event '" + existing.getTitle() + "' (ID #" + eventId + ")."));
    }

    public void openEvent(int eventId) {
        findEventOrThrow(eventId).open();
    }

    public void closeEvent(int eventId) {
        findEventOrThrow(eventId).close();
    }

    public void cancelEvent(int eventId) {
        findEventOrThrow(eventId).cancel();
    }

    public Participant addParticipant(int id, String name, ParticipantRole role) {
        if (name == null || name.trim().isEmpty()) {
            throw new RegistrationException("Participant name must not be blank.");
        }
        if (role == null) {
            throw new RegistrationException("Participant role must not be null.");
        }
        Participant participant = (role == ParticipantRole.STUDENT)
                ? new Student(id, name)
                : new Staff(id, name);
        participantRepo.add(participant);
        return participant;
    }

    public void registerParticipant(int participantId, int eventId) {
        Participant participant = findParticipantOrThrow(participantId);
        CampusEvent event = findEventOrThrow(eventId);
        event.register(participant);
    }

    public void cancelRegistration(int participantId, int eventId) {
        Participant participant = findParticipantOrThrow(participantId);
        CampusEvent event = findEventOrThrow(eventId);
        event.cancelRegistration(participant);
    }

    /**
     * Swaps the registration policy of an event at runtime (delegated to current EventState)
     * and returns the previous policy so {@link command.ChangePolicyCommand} can undo.
     */
    public RegistrationPolicy changePolicy(int eventId, RegistrationPolicy newPolicy) {
        if (newPolicy == null) {
            throw new RegistrationException("New policy must not be null.");
        }
        CampusEvent event = findEventOrThrow(eventId);
        RegistrationPolicy previous = event.getPolicy();
        event.changePolicy(newPolicy);
        return previous;
    }

    public List<CampusEvent> listEvents() {
        return eventRepo.findAll();
    }

    public List<CampusEvent> searchEvents(String keyword) {
        return eventRepo.searchByTitle(keyword);
    }

    public List<Participant> listParticipants() {
        return participantRepo.findAll();
    }

    public CampusEvent getEvent(int eventId) {
        return findEventOrThrow(eventId);
    }

    public List<String> getAuditLog() {
        return auditLogger.getEntries();
    }

    public List<String> getAuditLog(int eventId) {
        List<String> entries = auditLogger.getEntriesForEvent(eventId);
        if (entries.isEmpty()) {
            findEventOrThrow(eventId);
        }
        return entries;
    }

    public List<String> getParticipantNotifications(int participantId) {
        return findParticipantOrThrow(participantId).getNotifications();
    }

    private CampusEvent findEventOrThrow(int id) {
        return eventRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No event found with ID #" + id + "."));
    }

    private Participant findParticipantOrThrow(int id) {
        return participantRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No participant found with ID #" + id + "."));
    }
}
