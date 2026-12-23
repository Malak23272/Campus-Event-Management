package observer;

import view.ConsoleView;

public class Dashboard implements EventObserver {
    private final ConsoleView view; //program to interface, only 1 console view for view and dashboard

    public Dashboard(ConsoleView view) {
        this.view = view;
    }

    @Override
    public void update(EventNotification n) {
        String person = (n.getParticipantId() == null) ? " no one" : " participant " + n.getParticipantId();
        view.showMessage("Dashboard: " + n.getType() + " event " + n.getEventId() + person +
                " seats left " + n.getSeatsLeft() + " " + n.getMessage() + " " + n.getTimestamp());
    }
}


