import command.CommandInvoker;
import controller.EventController;
import facade.EventManagementFacade;
import java.time.LocalDate;
import model.ParticipantRole;
import observer.AuditLogger;
import observer.Dashboard;
import observer.EventPublisher;
import observer.ParticipantNotifier;
import policy.PolicyFactory;
import repository.EventRepository;
import repository.ParticipantRepository;
import view.ConsoleView;

public class Main {
    public static void main(String[] args) {
        ConsoleView view = new ConsoleView();
        EventPublisher eventPublisher = new EventPublisher();
        ParticipantRepository participantRepository = new ParticipantRepository();
        EventRepository eventRepository = new EventRepository();
        AuditLogger auditLogger = new AuditLogger();
        EventManagementFacade facade = new EventManagementFacade(eventRepository, participantRepository, eventPublisher,
                auditLogger);
        ParticipantNotifier notifier = new ParticipantNotifier(participantRepository);
        Dashboard dashboard = new Dashboard(view);
        CommandInvoker invoker = new CommandInvoker();
        EventController controller = new EventController(facade, invoker, view);

        eventPublisher.subscribe(auditLogger);
        eventPublisher.subscribe(notifier);
        eventPublisher.subscribe(dashboard);

        seedSampleData(facade);

        controller.start();
    }

    private static void seedSampleData(EventManagementFacade facade) {
        facade.addParticipant(101, "Lana", ParticipantRole.STUDENT);
        facade.addParticipant(102, "Malak", ParticipantRole.STUDENT);
        facade.addParticipant(103, "Mossad", ParticipantRole.STUDENT);
        facade.addParticipant(201, "Dr. Nouran", ParticipantRole.STAFF);

        facade.createEvent("AI Workshop", LocalDate.of(2026, 11, 15), 2,
                PolicyFactory.create("StaffPriorityPolicy"));

        facade.createEvent("Student Hackathon", LocalDate.of(2026, 12, 10), 2,
                PolicyFactory.create("StudentOnlyPolicy"));

        facade.createEvent("Faculty Seminar", LocalDate.of(2026, 12, 15), 1,
                PolicyFactory.create("StaffOnlyPolicy"));
    }
}
