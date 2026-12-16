package model;

import java.time.LocalDate;
import java.util.List;
import observer.EventPublisher;
import observer.NotificationType;
import policy.RegistrationPolicy;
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
        throw new UnsupportedOperationException("TODO");
    }

    public void register(Participant p) {
        throw new UnsupportedOperationException("TODO");
    }

    public void cancelRegistration(Participant p) {
        throw new UnsupportedOperationException("TODO");
    }

    public void open() {
        throw new UnsupportedOperationException("TODO");
    }

    public void close() {
        throw new UnsupportedOperationException("TODO");
    }

    public void cancel() {
        throw new UnsupportedOperationException("TODO");
    }

    public void changePolicy(RegistrationPolicy policy) {
        throw new UnsupportedOperationException("TODO");
    }

    public int getAvailableSeats() {
        throw new UnsupportedOperationException("TODO");
    }

    public String getStatus() {
        throw new UnsupportedOperationException("TODO");
    }

    public int getId() {
        throw new UnsupportedOperationException("TODO");
    }

    public String getTitle() {
        throw new UnsupportedOperationException("TODO");
    }

    public LocalDate getDate() {
        throw new UnsupportedOperationException("TODO");
    }

    public int getCapacity() {
        throw new UnsupportedOperationException("TODO");
    }

    public boolean isRegistered(Participant p) {
        throw new UnsupportedOperationException("TODO");
    }

    public boolean isWaitlisted(Participant p) {
        throw new UnsupportedOperationException("TODO");
    }

    public RegistrationPolicy getPolicy() {
        throw new UnsupportedOperationException("TODO");
    }

    public void setState(EventState s) {
        throw new UnsupportedOperationException("TODO");
    }

    public void applyPolicy(RegistrationPolicy p) {
        throw new UnsupportedOperationException("TODO");
    }

    public void addRegistration(Participant p) {
        throw new UnsupportedOperationException("TODO");
    }

    public boolean removeRegistration(Participant p) {
        throw new UnsupportedOperationException("TODO");
    }

    public void addToWaitlist(Participant p) {
        throw new UnsupportedOperationException("TODO");
    }

    public void removeFromWaitlist(Registration r) {
        throw new UnsupportedOperationException("TODO");
    }

    public List<Registration> getWaitlist() {
        throw new UnsupportedOperationException("TODO");
    }

    public void publish(NotificationType type, Participant p, String msg) {
        throw new UnsupportedOperationException("TODO");
    }
}
