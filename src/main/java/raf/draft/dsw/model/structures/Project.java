package raf.draft.dsw.model.structures;


import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.message.generator.Message;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.observer.IPublisher;
import raf.draft.dsw.observer.ISubscriber;

import java.awt.*;
import java.util.ArrayList;


public class Project extends DraftNodeComposite implements IPublisher<ProjectEvent> {
    public String name;
    @Setter
    @Getter
    public String author ="";
    @Setter
    @Getter
    public String resource_path = "/";

    private ArrayList<ISubscriber> subscribers = new ArrayList<>();

    public Project(String name, DraftNode parent) {
        super(name, parent);
    }

    @Override
    public void addChild(DraftNode node) {
        if(node instanceof Building || node instanceof Room){
            getChildDraftNodes().add(node);
        }
        else{
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NODE_CANNOT_BE_ADDED);
        }
    }

    @Override
    public void addSubscriber(ISubscriber<ProjectEvent> subscriber) {
        if(!subscribers.contains(subscriber) && subscriber != null){
            subscribers.add((ISubscriber<ProjectEvent>) subscriber);
        }
    }

    @Override
    public void removeSubscriber(ISubscriber<ProjectEvent> subscriber) {
        if(subscribers.contains(subscriber) && subscriber != null)
            subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers(ProjectEvent projectEvent) {
        for (ISubscriber<ProjectEvent> subscriber : this.subscribers) {
            subscriber.update(projectEvent);
        }
    }

    @Override
    public <Project> void reloadDraftNode(Project node) {
        if (node instanceof DraftNode) {
            ProjectEvent projectEvent = new ProjectEvent(ProjectEvent.EventType.CLEAR, (raf.draft.dsw.model.structures.Project) node);
            notifySubscribers(projectEvent);
        }
    }


}
