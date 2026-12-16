package repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import model.Participant;
import model.ParticipantRole;

public class ParticipantRepository implements Repository<Participant> {
    private Map<Integer, Participant> participants;

    @Override
    public void add(Participant p) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public Optional<Participant> findById(int id) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public List<Participant> findAll() {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public boolean exists(int id) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public boolean remove(int id) {
        throw new UnsupportedOperationException("TODO");
    }

    public List<Participant> findByRole(ParticipantRole role) {
        throw new UnsupportedOperationException("TODO");
    }
}
