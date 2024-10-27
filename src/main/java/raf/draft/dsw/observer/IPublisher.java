package raf.draft.dsw.observer;

import java.util.Observer;

public interface IPublisher {
    void addSubscriber(Object object);
    void removeSubscriber(Object object);
    void notifySubscribers(Object object, Enum e);
}
