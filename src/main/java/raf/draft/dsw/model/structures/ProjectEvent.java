package raf.draft.dsw.model.structures;

/***
 * This class is a wrapper of the Project object and is needed in order to send
 * subscribers of the Project object not only the project itself,
 * but also actions so that subscribers know what needs to be done
 */
public class ProjectEvent {
    public enum EventType { UPDATE, CLEAR }

    private EventType eventType;
    private Project project;

    public ProjectEvent(EventType eventType, Project project) {
        this.eventType = eventType;
        this.project = project;
    }

    public EventType getEventType() { return eventType; }
    public Project getProject() { return project; }
}

