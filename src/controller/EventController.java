package controller;

import command.CancelRegistrationCommand;
import command.ChangePolicyCommand;
import command.Command;
import command.CommandInvoker;
import command.CreateEventCommand;
import command.RegisterCommand;
import facade.EventManagementFacade;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Objects;
import model.ParticipantRole;
import policy.PolicyFactory;
import policy.RegistrationPolicy;
import view.ConsoleView;

public class EventController {
    private EventManagementFacade facade;
    private CommandInvoker invoker;
    private ConsoleView view;

    public EventController(EventManagementFacade f, CommandInvoker inv, ConsoleView v) {
        this.facade = Objects.requireNonNull(f, "Facade cannot be null.");
        this.invoker = Objects.requireNonNull(inv, "CommandInvoker cannot be null.");
        this.view = Objects.requireNonNull(v, "ConsoleView cannot be null.");
    }

    public void start() {
        boolean running = true;
        try {
            while (running) {
                int choice = view.showMenu();
                try {
                    switch (choice) {
                        case 1 -> handleCreateEvent();
                        case 2 -> handleOpenEvent();
                        case 3 -> handleCloseEvent();
                        case 4 -> handleCancelEvent();
                        case 5 -> handleListEvents();
                        case 6 -> handleSearchEvents();
                        case 7 -> handleAddParticipant();
                        case 8 -> handleRegister();
                        case 9 -> handleCancelRegistration();
                        case 10 -> handleChangePolicy();
                        case 11 -> handleShowParticipants();
                        case 12 -> handleShowLogs();
                        case 13 -> handleShowNotifications();
                        case 14 -> handleShowHistory();
                        case 15 -> handleUndo();
                        case 0 -> {
                            view.showMessage("Goodbye!");
                            running = false;
                        }
                        default -> view.showError("Invalid menu option: " + choice);
                    }
                } catch (Exception e) {
                    String msg = (e.getMessage() != null && !e.getMessage().isBlank())
                            ? e.getMessage()
                            : e.getClass().getSimpleName();
                    view.showError(msg);
                }
            }
        } finally {
            view.close();
        }
    }

    private void handleCreateEvent() {
        String title = view.prompt("Event title");
        LocalDate date = promptDate("Event date (YYYY-MM-DD)");
        int capacity = view.promptInt("Capacity");
        RegistrationPolicy policy = promptPolicy("Policy type");

        Command cmd = new CreateEventCommand(facade, title, date, capacity, policy);
        invoker.execute(cmd);
        view.showMessage("Event created successfully.");
    }

    private void handleOpenEvent() {
        int eventId = view.promptInt("Event ID");
        facade.openEvent(eventId);
        view.showMessage("Event " + eventId + " opened.");
    }

    private void handleCloseEvent() {
        int eventId = view.promptInt("Event ID");
        facade.closeEvent(eventId);
        view.showMessage("Event " + eventId + " closed.");
    }

    private void handleCancelEvent() {
        int eventId = view.promptInt("Event ID");
        facade.cancelEvent(eventId);
        view.showMessage("Event " + eventId + " cancelled.");
    }

    private void handleListEvents() {
        view.showEvents(facade.listEvents());
    }

    private void handleSearchEvents() {
        String keyword = view.prompt("Search keyword");
        view.showEvents(facade.searchEvents(keyword));
    }

    private void handleAddParticipant() {
        int id = view.promptInt("Participant ID");
        String name = view.prompt("Participant name");
        String roleInput = view.prompt("Role (STUDENT/STAFF)");
        ParticipantRole role;
        try {
            role = ParticipantRole.valueOf(roleInput.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid role '" + roleInput + "'. Expected STUDENT or STAFF.");
        }
        facade.addParticipant(id, name, role);
        view.showMessage("Participant added successfully.");
    }

    private void handleRegister() {
        int participantId = view.promptInt("Participant ID");
        int eventId = view.promptInt("Event ID");
        Command cmd = new RegisterCommand(facade, participantId, eventId);
        invoker.execute(cmd);
        view.showMessage("Registration request processed.");
    }

    private void handleCancelRegistration() {
        int participantId = view.promptInt("Participant ID");
        int eventId = view.promptInt("Event ID");
        Command cmd = new CancelRegistrationCommand(facade, participantId, eventId);
        invoker.execute(cmd);
        view.showMessage("Registration cancelled.");
    }

    private void handleChangePolicy() {
        int eventId = view.promptInt("Event ID");
        RegistrationPolicy newPolicy = promptPolicy("New policy type");
        Command cmd = new ChangePolicyCommand(facade, eventId, newPolicy);
        invoker.execute(cmd);
        view.showMessage("Registration policy updated.");
    }

    private void handleShowParticipants() {
        view.showParticipants(facade.listParticipants());
    }

    private void handleShowLogs() {
        String filter = view.prompt("Event ID (leave blank for all logs)");
        if (filter == null || filter.trim().isEmpty()) {
            view.showLogs(facade.getAuditLog());
        } else {
            try {
                int eventId = Integer.parseInt(filter.trim());
                view.showLogs(facade.getAuditLog(eventId));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid event ID: " + filter);
            }
        }
    }

    private void handleShowNotifications() {
        int participantId = view.promptInt("Participant ID");
        view.showNotifications(facade.getParticipantNotifications(participantId));
    }

    private void handleShowHistory() {
        view.showHistory(invoker.getHistory());
    }

    private void handleUndo() {
        if (invoker.isEmpty()) {
            view.showMessage("Nothing to undo.");
            return;
        }
        invoker.undoLast();
        view.showMessage("Last command undone.");
    }

    private LocalDate promptDate(String label) {
        String input = view.prompt(label);
        try {
            return LocalDate.parse(input.trim());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date '" + input + "'. Expected format: YYYY-MM-DD.");
        }
    }

    private RegistrationPolicy promptPolicy(String label) {
        List<String> types = PolicyFactory.availableTypes();
        if (types != null && !types.isEmpty()) {
            view.showMessage("Available policies: " + String.join(", ", types));
        }
        String policyType = view.prompt(label);
        return PolicyFactory.create(policyType);
    }
}
