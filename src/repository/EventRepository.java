package repository;

import exception.DuplicateEntityException;
import model.CampusEvent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * In-memory repository for {@link CampusEvent} entities.
 */
public class EventRepository implements Repository<CampusEvent> {
    private final Map<Integer, CampusEvent> events = new LinkedHashMap<>();
    private int nextId = 1;

    public int nextId() {
        return nextId++;
    }

    @Override
    public void add(CampusEvent event) {
        if (events.containsKey(event.getId())) {
            throw new DuplicateEntityException("Event with ID " + event.getId() + " already exists.");
        }
        events.put(event.getId(), event);
    }

    @Override
    public Optional<CampusEvent> findById(int id) {
        return Optional.ofNullable(events.get(id));
    }

    @Override
    public List<CampusEvent> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(events.values()));
    }

    @Override
    public boolean exists(int id) {
        return events.containsKey(id);
    }

    @Override
    public boolean remove(int id) {
        return events.remove(id) != null;
    }

    public List<CampusEvent> searchByTitle(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return findAll();
        }
        String lower = keyword.trim().toLowerCase();
        return events.values().stream()
                .filter(e -> e.getTitle().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }

    public List<CampusEvent> findWithAvailableSeats() {
        return events.values().stream()
                .filter(e -> e.getAvailableSeats() > 0)
                .collect(Collectors.toList());
    }
}
