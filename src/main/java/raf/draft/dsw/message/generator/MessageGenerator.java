package raf.draft.dsw.message.generator;

import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.observer.IPublisher;
import raf.draft.dsw.observer.ISubscriber;

import java.util.ArrayList;

public class MessageGenerator implements IPublisher {
    private final ArrayList<ISubscriber> subscribers = new ArrayList<>();
    private Message msg;

    //Add more message
    public void generateMessage(Enum e){
        if(e.equals(ErrorType.NAME_CANNOT_BE_EMPTY)){
            msg = new Message("Ime ne sme biti prazno.", (ErrorType) e);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.NODE_CANNOT_BE_DELETED)){
            msg = new Message("ProjectExplorer ne može biti obrisan.", (ErrorType) e);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.NAME_EXISTS)){
            msg = new Message("Ime vec postoji.", (ErrorType) e);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.NODE_CANNOT_BE_ADDED)){
            msg = new Message("Nije moguce dodati cvor.", (ErrorType) e);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.CANNOT_ADD_TO_ROOM)){
            msg = new Message("Nije moguce dodati cvor na sobu.", (ErrorType) e);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.NOTHING_SELECTED)){
            msg = new Message("Nothing is selected.", (ErrorType) e);
            notifySubscribers(msg);
        }

    }
    @Override
    public void addSubscriber(ISubscriber subscriber) {
        if(!subscribers.contains(subscriber) && subscriber != null){
            subscribers.add((ISubscriber) subscriber);
        }
    }

    @Override
    public void removeSubscriber(ISubscriber subscriber) {
        if(subscribers.contains(subscriber) && subscriber != null)
            subscribers.remove(subscriber);

    }

    @Override
    public void notifySubscribers(Message message) {
        for(ISubscriber subscriber : subscribers){
            subscriber.update(message);
        }
    }
}
