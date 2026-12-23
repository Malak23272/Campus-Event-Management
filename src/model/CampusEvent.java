package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import observer.EventNotification;
import observer.EventPublisher;
import observer.NotificationType;
import policy.RegistrationPolicy;
import state.DraftState;
import state.EventState;

public class CampusEvent {
    private int id;
    private String title;
    private LocalDate date;
    private int capacity;
    private EventState state;
    private RegistrationPolicy policy;
    private List<Registration> registrations;
    private List<Registration> waitlist;
    private EventPublisher publisher;

    public CampusEvent(int id, String title, LocalDate date, int cap,
                       RegistrationPolicy policy, EventPublisher pub) {
        this.id = id;
        this.title = title;
        this.date = date;
        this.capacity = cap;
        this.policy = policy;
        this.publisher = pub;
        this.state = new DraftState();
        this.registrations = new ArrayList<>();
        this.waitlist = new ArrayList<>();
    }

   public void register(Participant p) {
        state.register(this, p);
    }

    public void cancelRegistration(Participant p) {
        state.cancelRegistration(this, p);
    }

    public void open() {
        state.open(this);
    }

    public void close() {
        state.close(this);
    }

    public void cancel() {
        state.cancel(this);
    }

    public void changePolicy(RegistrationPolicy policy) {
        state.changePolicy(this, policy);
    }

    public int getAvailableSeats() {
        return capacity - registrations.size();
    }

    public String getStatus() {
        return state.getName();
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isRegistered(Participant p) {
        for (Registration r : registrations) {
            if (r.getParticipant().getId() == p.getId()) {
                return true;
            }
        }
        return false;
    }

    public boolean isWaitlisted(Participant p) {
       for (Registration r : waitlist) {
            if (r.getParticipant().getId() == p.getId()) {
                return true;
            }
        }
        return false;
    }

    public RegistrationPolicy getPolicy() {
        return policy;
    }

    public void setState(EventState s) {
        this.state = s;
    }

    public void applyPolicy(RegistrationPolicy p) {
        this.policy = p;
    }

    public void addRegistration(Participant p) {
        registrations.add(new Registration(p));
    }

    public boolean removeRegistration(Participant p) {
        for (int i = 0; i < registrations.size(); i++) {
            if (registrations.get(i).getParticipant().getId() == p.getId()) {
                registrations.remove(i);
                return true;
            }
        }
        return false;
    }

    public void addToWaitlist(Participant p) {
        waitlist.add(new Registration(p));
    }

    public void removeFromWaitlist(Registration r) {
        waitlist.remove(r);
    }

    public List<Registration> getWaitlist() {
        return Collections.unmodifiableList(waitlist);
    }

    public void publish(NotificationType type, Participant p, String msg) {
        if (publisher != null) {
        Integer participantId = (p != null) ? p.getId() : null;
        EventNotification notification = new EventNotification(
            type,
            this.id,
            participantId,
            this.getAvailableSeats(),
            msg
        );
        publisher.publish(notification);
    }
    }
}
