package raf.draft.dsw.model.sync;

import raf.draft.dsw.observer.IPublisher;
import raf.draft.dsw.observer.ISubscriber;

import java.util.ArrayList;

public class SyncManager implements IPublisher<SyncEvent> {

    private ArrayList<ISubscriber> subscribers = new ArrayList<>();

    @Override
    public void addSubscriber(ISubscriber<SyncEvent> subscriber) {
        if(!subscribers.contains(subscriber) && subscriber != null){
            subscribers.add((ISubscriber<SyncEvent>) subscriber);
        }
    }

    @Override
    public void removeSubscriber(ISubscriber<SyncEvent> subscriber) {
        if(subscribers.contains(subscriber) && subscriber != null)
            subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers(SyncEvent event) {
        for (ISubscriber<SyncEvent> subscriber : this.subscribers) {
            subscriber.update(event);
        }
    }

    public void synchronize(SyncEvent event) {
        notifySubscribers(event);
    }

}
