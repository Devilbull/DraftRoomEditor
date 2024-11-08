package raf.draft.dsw.model.sync;

import raf.draft.dsw.model.structures.Project;

/***
 * This class is a wrapper of the Project object and is needed in order to send
 * subscribers of the Project object not only the project itself,
 * but also actions so that subscribers know what needs to be done
 */
public class SyncEvent {
    public enum EventType { RELOAD, CLEAR }

    private EventType eventType;
    private Project project;

    public SyncEvent(EventType eventType, Project project) {
        this.eventType = eventType;
        this.project = project;
    }

    public EventType getEventType() { return eventType; }
    public Project getProject() { return project; }
}

