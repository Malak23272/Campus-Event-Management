package observer;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class EventPublisher { //subject
    private final List<EventObserver> observers;

    public EventPublisher(){
        observers = new ArrayList<>();
    }


    public void subscribe(EventObserver o) {
        Objects.requireNonNull(o, "Observer cannot be null.");
        if(!observers.contains(o)){
            observers.add(o);
        }
    }

    public void unsubscribe(EventObserver o) {
        if(observers.contains(o)){
            observers.remove(o);
        }
    }

    public void publish(EventNotification n) {
        Objects.requireNonNull(n, "Notification cannot be null.");
        for(EventObserver o : observers){
            o.update(n);
        }
    }
}
