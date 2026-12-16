package model;

import java.util.List;

public abstract class Participant {
    private int id;
    private String name;
    private List<String> notifications;

    public Participant(int id, String name) {
        throw new UnsupportedOperationException("TODO");
    }

    public int getId() {
        throw new UnsupportedOperationException("TODO");
    }

    public String getName() {
        throw new UnsupportedOperationException("TODO");
    }

    public abstract ParticipantRole getRole();

    public void addNotification(String msg) {
        throw new UnsupportedOperationException("TODO");
    }

    public List<String> getNotifications() {
        throw new UnsupportedOperationException("TODO");
    }
}
