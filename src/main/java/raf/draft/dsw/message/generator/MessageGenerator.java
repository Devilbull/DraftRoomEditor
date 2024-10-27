package raf.draft.dsw.message.generator;

import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.observer.IPublisher;
import raf.draft.dsw.observer.ISubscriber;

import java.util.ArrayList;

public class MessageGenerator implements IPublisher {
    private ArrayList<ISubscriber> subscribers = new ArrayList<>();
    private Message msg;

    //Add more message
    public void generateMessage(Enum e){
        if(e.equals(ErrorType.NAME_CANNOT_BE_EMPTY)){
            msg = new Message("Ime ne sme biti prazno.", (ErrorType) e);
            notifySubscribers(msg, e);
        }
        if(e.equals(ErrorType.NODE_CANNOT_BE_DELETED)){
            msg = new Message("ProjectExplorer ne može biti obrisan.", (ErrorType) e);
            notifySubscribers(msg, e);
        }
        if(e.equals(ErrorType.NAME_EXISTS)){
            msg = new Message("Ime vec postoji.", (ErrorType) e);
            notifySubscribers(msg, e);
        }

    }
    @Override
    public void addSubscriber(Object object) {
        if(!subscribers.contains(object) && object != null && object instanceof ISubscriber){
            subscribers.add((ISubscriber) object);
        }
    }

    @Override
    public void removeSubscriber(Object object) {
        if(subscribers.contains(object) && object != null)
            subscribers.remove(object);

    }

    @Override
    public void notifySubscribers(Object object, Enum e) {
        for(ISubscriber subscriber : subscribers){
            subscriber.update(object, e);
        }
    }
}
