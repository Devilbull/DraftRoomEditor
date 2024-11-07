package raf.draft.dsw.model.structures;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.message.generator.Message;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.observer.IPublisher;
import raf.draft.dsw.observer.ISubscriber;

import java.util.ArrayList;

public class Building extends DraftNodeComposite {
//    public class Building extends DraftNodeComposite implements IPublisher<raf.draft.dsw.model.structures.Building> {
//    private final ArrayList<ISubscriber> subscribers = new ArrayList<>();
    public Building(String name, DraftNode parent) {
        super(name, parent);
    }

    @Override
    public void addChild(DraftNode node) {
        if(node instanceof Room){
            getChildDraftNodes().add(node);
        }
        else{
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NODE_CANNOT_BE_ADDED);
        }
    }

//    @Override
//    public void addSubscriber(ISubscriber<Building> subscriber) {
//        if(!subscribers.contains(subscriber) && subscriber != null){
//            subscribers.add((ISubscriber<Building>) subscriber);
//        }
//    }
//
//    @Override
//    public void removeSubscriber(ISubscriber<Building> subscriber) {
//        if(subscribers.contains(subscriber) && subscriber != null)
//            subscribers.remove(subscriber);
//    }
//
//    @Override
//    public void notifySubscribers(Building building) {
//        for (ISubscriber<Building> subscriber : this.subscribers) {
//            subscriber.update(building);
//        }
//    }

    /**
     * Because TabbedPaneView.java realised completely by type Project (all methods requires object Project to do smth) so here we just get Project.
     * and don't implement Observer pattern for Building
     */
    @Override
    public <Building> void reloadDraftNode(Building draftNode) {
//        notifySubscribers((raf.draft.dsw.model.structures.Building) node);

        if (draftNode instanceof DraftNode) {
            DraftNode parentNode = ((DraftNode) draftNode).getParent();

            if (parentNode instanceof raf.draft.dsw.model.structures.Project) {
                ProjectEvent projectEvent = new ProjectEvent(ProjectEvent.EventType.UPDATE, (raf.draft.dsw.model.structures.Project) parentNode);
                ((raf.draft.dsw.model.structures.Project) parentNode).reloadDraftNode(projectEvent);
            }
        }


    }
}
