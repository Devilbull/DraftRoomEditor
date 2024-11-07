package raf.draft.dsw.observer;

import raf.draft.dsw.message.generator.Message;

public interface IPublisher<T> {
    void addSubscriber(ISubscriber<T> subscriber);
    void removeSubscriber(ISubscriber<T> subscriber);
    void notifySubscribers(T object);

    // notifySubscribers(Notification notification ...
}
