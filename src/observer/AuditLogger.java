package observer;

import java.util.ArrayList;
import java.util.List;

public class AuditLogger implements EventObserver {
    private final List<String> entries;

    public AuditLogger(){
        entries = new ArrayList<>();
    }

    @Override
    public void update(EventNotification n) {
        entries.add("Event " + n.getEventId() + ": "
                + n.getTimestamp() + " " + n.getType()
                + " - " + n.getMessage());
    }

    public List<String> getEntries() {
        return new ArrayList<>(entries); //return new copy not reference to our logs
    }

    public List<String> getEntriesForEvent(int eventId) {
        List<String> copy = new ArrayList<>();
        for(String e : entries){
            if(e.startsWith("Event " + eventId + ": ")){
                copy.add(e);
            }
        }
        return copy;
    }
}
