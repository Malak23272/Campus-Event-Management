package observer;

import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDate;

public class EventNotification {
    private final NotificationType type;
    private final int eventId;
    private final Integer participantId;
    private final int seatsLeft;
    private final String message;
    private final LocalDateTime timestamp;

    public EventNotification(NotificationType type, int eventId, Integer participantId,
                             int seatsLeft, String msg) {
        this.type = type;
        this.eventId = eventId;
        this.participantId = participantId;
        this.seatsLeft = seatsLeft;
        message = msg;
        timestamp = LocalDateTime.now();
    }

    public NotificationType getType() {
        return type;
    }

    public int getEventId() {
        return eventId;
    }

    public Integer getParticipantId() {
        return participantId;
    }

    public int getSeatsLeft() {
        return seatsLeft;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
