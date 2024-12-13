package raf.draft.dsw.model.sync;

import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;

/***
 * This class is a wrapper of the Project object and is needed in order to send
 * subscribers of the Project actions so that subscribers know what needs to be done
 */
public class SyncEvent {
    public enum EventType { RELOAD, CLEAR, REMOVE_ROOM }

    private EventType eventType;
    private Room room;
    private Project project;

    public SyncEvent(EventType eventType) {
        this.eventType = eventType;
    }

    public SyncEvent(EventType eventType, Room room) {
        this.eventType = eventType;
        this.room = room;
    }

    public SyncEvent(EventType eventType, Project project) {
        this.eventType = eventType;
        this.project = project;
    }

    public EventType getEventType() { return eventType; }
    public Project getProject() { return project; }
    public Room getRoom() { return room; }
}

