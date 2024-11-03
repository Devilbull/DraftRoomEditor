package raf.draft.dsw.model.structures;

import raf.draft.dsw.message.generator.Message;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeLeaf;
import raf.draft.dsw.observer.IPublisher;
import raf.draft.dsw.observer.ISubscriber;

import java.util.ArrayList;

public class Room extends DraftNodeLeaf implements IPublisher {
    private final ArrayList<ISubscriber> subscribers = new ArrayList<>();
    public Room(String name, DraftNode parent) { super(name, parent); }
    @Override
    public void addSubscriber(ISubscriber subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void removeSubscriber(ISubscriber subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers(Message message) {
        for(ISubscriber subscriber : subscribers){
            subscriber.update(message);
        }
    }
}
