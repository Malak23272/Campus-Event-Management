package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Participant {
    private int id;
    private String name;
    private List<String> notifications;

    public Participant(int id, String name) {
        this.id = id;
        this.name = name;
        this.notifications = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public abstract ParticipantRole getRole();

    public void addNotification(String msg) {
        notifications.add(msg);
    }

    public List<String> getNotifications() {
        return Collections.unmodifiableList(notifications);
    }

}
