import command.CommandInvoker;
import controller.EventController;
import facade.EventManagementFacade;
import observer.AuditLogger;
import observer.Dashboard;
import observer.EventPublisher;
import observer.ParticipantNotifier;
import repository.EventRepository;
import repository.ParticipantRepository;
import view.ConsoleView;

    void main() {
        ConsoleView view = new ConsoleView();
        EventPublisher eventPublisher = new EventPublisher();
        ParticipantRepository participantRepository = new ParticipantRepository();
        EventRepository eventRepository = new EventRepository();
        AuditLogger auditLogger = new AuditLogger();
        EventManagementFacade facade = new EventManagementFacade(eventRepository, participantRepository, eventPublisher, auditLogger);
        ParticipantNotifier notifier = new ParticipantNotifier(participantRepository);
        Dashboard dashboard = new Dashboard(view);
        CommandInvoker invoker = new CommandInvoker();
        EventController controller = new EventController(facade, invoker, view);


        eventPublisher.subscribe(auditLogger);
        eventPublisher.subscribe(notifier);
        eventPublisher.subscribe(dashboard);

        controller.start();
    }

