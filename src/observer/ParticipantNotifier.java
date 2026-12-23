package observer;

import model.Participant;
import repository.ParticipantRepository;

import java.util.Optional;

public class ParticipantNotifier implements EventObserver {
    private final ParticipantRepository participantRepo;

    public ParticipantNotifier(ParticipantRepository repo) {
       this.participantRepo = repo;
    }

    @Override
    public void update(EventNotification n) {
        if (n.getParticipantId() == null) return;
        Optional<Participant> p = participantRepo.findById(n.getParticipantId());
        p.ifPresent(participant -> participant.addNotification("Event " + n.getEventId() + ": " + n.getMessage()
                + " seats left: " + n.getSeatsLeft()));

        //lambda expression to create new Participant from p if exists
    }
}
