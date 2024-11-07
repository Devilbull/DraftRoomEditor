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


public class Project extends DraftNodeComposite implements IPublisher<Project> {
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
    public void addSubscriber(ISubscriber<Project> subscriber) {
        if(!subscribers.contains(subscriber) && subscriber != null){
            subscribers.add((ISubscriber<Project>) subscriber);
        }
    }

    @Override
    public void removeSubscriber(ISubscriber<Project> subscriber) {
        if(subscribers.contains(subscriber) && subscriber != null)
            subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers(Project project) {
        for (ISubscriber<Project> subscriber : this.subscribers) {
            subscriber.update(project);
        }
    }
}
