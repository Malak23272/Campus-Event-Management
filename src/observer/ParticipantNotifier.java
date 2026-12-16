package observer;

import repository.ParticipantRepository;

public class ParticipantNotifier implements EventObserver {
    private ParticipantRepository participantRepo;

    public ParticipantNotifier(ParticipantRepository repo) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public void update(EventNotification n) {
        throw new UnsupportedOperationException("TODO");
    }
}
