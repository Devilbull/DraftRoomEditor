package raf.draft.dsw.model.structures;

import raf.draft.dsw.message.generator.Message;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeLeaf;
import raf.draft.dsw.observer.IPublisher;
import raf.draft.dsw.observer.ISubscriber;

import java.util.ArrayList;

public class Room extends DraftNode implements IPublisher<Room> {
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
}
