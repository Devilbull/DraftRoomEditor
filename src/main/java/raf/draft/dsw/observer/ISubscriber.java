package raf.draft.dsw.observer;

import raf.draft.dsw.message.generator.Message;

public interface ISubscriber {
    void update(Message message);
}
