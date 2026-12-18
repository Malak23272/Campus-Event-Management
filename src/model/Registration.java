package model;

import java.time.LocalDateTime;

public class Registration {
    private Participant participant;
    private LocalDateTime registeredAt;

    public Registration(Participant p) {
        this.participant = p;
        this.registeredAt = LocalDateTime.now();
        
    }

    public Participant getParticipant() {
        return participant;
    }

    public LocalDateTime getRegisteredAt() {
        return registeredAt;
    }
}
