package raf.draft.dsw.model.structures;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeLeaf;
import raf.draft.dsw.observer.IPublisher;
import raf.draft.dsw.observer.ISubscriber;

import java.util.ArrayList;

public class Room extends DraftNodeLeaf implements IPublisher<Room> {
    private final ArrayList<ISubscriber<Room>> subscribers = new ArrayList<>();
    public Room(String name, DraftNode parent) { super(name, parent); }
    @Override
    public void addSubscriber(ISubscriber<Room> subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void removeSubscriber(ISubscriber<Room> subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers(Room room) {
        for(ISubscriber<Room> subscriber : subscribers){
            subscriber.update(room);
        }
    }

    /**
     * Because TabbedPaneView.java realised completely by type Project (all methods requires object Project to do smth) so here we just get Project.
     */
    @Override
    public <Room> void reloadDraftNode(Room node) {
        if (node instanceof DraftNode) {
            DraftNode parentNode = ((DraftNode) node).getParent();
            Project projectNode;

            if (parentNode instanceof Building) {
                projectNode = (Project) parentNode.getParent();
            } else {
                projectNode = (Project) parentNode;
            }

            ProjectEvent projectEvent = new ProjectEvent(ProjectEvent.EventType.RELOAD, projectNode);
            projectNode.notifySubscribers(projectEvent);
        }
    }
}
