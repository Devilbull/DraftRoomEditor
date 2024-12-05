package raf.draft.dsw.model.sync;

/***
 * This class is a wrapper of the Project object and is needed in order to send
 * subscribers of the Project actions so that subscribers know what needs to be done
 */
public class SyncEvent {
    public enum EventType { RELOAD, CLEAR }

    private EventType eventType;

    public SyncEvent(EventType eventType) {
        this.eventType = eventType;
    }

    public EventType getEventType() { return eventType; }
}

