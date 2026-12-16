package repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import model.CampusEvent;

public class EventRepository implements Repository<CampusEvent> {
    private Map<Integer, CampusEvent> events;
    private int nextId;

    public int nextId() {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public void add(CampusEvent e) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public Optional<CampusEvent> findById(int id) {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public List<CampusEvent> findAll() {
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

    public List<CampusEvent> searchByTitle(String kw) {
        throw new UnsupportedOperationException("TODO");
    }

    public List<CampusEvent> findWithAvailableSeats() {
        throw new UnsupportedOperationException("TODO");
    }
}
