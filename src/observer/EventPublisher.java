package observer;

import java.util.ArrayList;
import java.util.List;

public class EventPublisher { //subject
    private final List<EventObserver> observers;

    public EventPublisher(){
        observers = new ArrayList<>();
    }


    public void subscribe(EventObserver o) {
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
        for(EventObserver o : observers){
            o.update(n);
        }
    }
}
