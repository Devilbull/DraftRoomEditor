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
//    public void addSubscriber(ISubscriber subscriber) {
//            subscribers.add(subscriber);
//    }
//
//    @Override
//    public void removeSubscriber(ISubscriber subscriber) {
//            subscribers.remove(subscriber);
//    }
//
//    @Override
//    public void notifySubscribers(Message message) {
//        for(ISubscriber subscriber : subscribers){
//            subscriber.update(message);
//        }
//    }
}
