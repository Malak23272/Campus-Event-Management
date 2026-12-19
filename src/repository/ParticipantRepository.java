package repository;

import exception.DuplicateEntityException;
import model.Participant;
import model.ParticipantRole;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * In-memory repository for {@link Participant} entities.
 */
public class ParticipantRepository implements Repository<Participant> {
    private final Map<Integer, Participant> participants = new LinkedHashMap<>();

    @Override
    public void add(Participant participant) {
        if (participants.containsKey(participant.getId())) {
            throw new DuplicateEntityException("Participant with ID " + participant.getId() + " already exists.");
        }
        participants.put(participant.getId(), participant);
    }

    @Override
    public Optional<Participant> findById(int id) {
        return Optional.ofNullable(participants.get(id));
    }

    @Override
    public List<Participant> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(participants.values()));
    }

    @Override
    public boolean exists(int id) {
        return participants.containsKey(id);
    }

    @Override
    public boolean remove(int id) {
        return participants.remove(id) != null;
    }

    public List<Participant> findByRole(ParticipantRole role) {
        return participants.values().stream()
                .filter(p -> p.getRole() == role)
                .collect(Collectors.toList());
    }
}
