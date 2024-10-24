package raf.draft.dsw.logger;

import raf.draft.dsw.message.generator.Message;
import raf.draft.dsw.observer.ISubscriber;

public interface Logger extends ISubscriber {
    void runLog(Message msg);
}
