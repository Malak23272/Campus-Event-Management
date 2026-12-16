package observer;

import java.time.LocalDateTime;

public class EventNotification {
    private NotificationType type;
    private int eventId;
    private Integer participantId;
    private int seatsLeft;
    private String message;
    private LocalDateTime timestamp;

    public EventNotification(NotificationType type, int eventId, Integer participantId,
                             int seatsLeft, String msg) {
        throw new UnsupportedOperationException("TODO");
    }

    public NotificationType getType() {
        throw new UnsupportedOperationException("TODO");
    }

    public int getEventId() {
        throw new UnsupportedOperationException("TODO");
    }

    public Integer getParticipantId() {
        throw new UnsupportedOperationException("TODO");
    }

    public int getSeatsLeft() {
        throw new UnsupportedOperationException("TODO");
    }

    public String getMessage() {
        throw new UnsupportedOperationException("TODO");
    }

    public LocalDateTime getTimestamp() {
        throw new UnsupportedOperationException("TODO");
    }
}
