package observer;

import java.util.List;

public class AuditLogger implements EventObserver {
    private List<String> entries;

    @Override
    public void update(EventNotification n) {
        throw new UnsupportedOperationException("TODO");
    }

    public List<String> getEntries() {
        throw new UnsupportedOperationException("TODO");
    }

    public List<String> getEntriesForEvent(int eventId) {
        throw new UnsupportedOperationException("TODO");
    }
}
