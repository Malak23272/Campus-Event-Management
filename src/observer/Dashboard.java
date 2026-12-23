package observer;

import view.ConsoleView;

public class Dashboard implements EventObserver {
    private final ConsoleView view; //program to interface, only 1 console view for view and dashboard

    public Dashboard(ConsoleView view) {
        this.view = view;
    }

    @Override
    public void update(EventNotification n) {
        view.showMessage("Dashboard: " + n.getType() + ", event " + n.getEventId() +
                ", seats left: " + n.getSeatsLeft() + ", " + n.getMessage() + ", " + n.getTimestamp());
    }
}


