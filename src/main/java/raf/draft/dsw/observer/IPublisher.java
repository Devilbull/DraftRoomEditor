package raf.draft.dsw.observer;

import raf.draft.dsw.message.generator.Message;

public interface IPublisher {
    void addSubscriber(ISubscriber subscriber);
    void removeSubscriber(ISubscriber subscriber);
    void notifySubscribers(Message message);

    // notifySubscribers(Notification notification ...
}
