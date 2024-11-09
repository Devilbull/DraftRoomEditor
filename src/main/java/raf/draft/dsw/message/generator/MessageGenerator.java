package raf.draft.dsw.message.generator;

import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.observer.IPublisher;
import raf.draft.dsw.observer.ISubscriber;

import java.util.ArrayList;

public class MessageGenerator implements IPublisher<Message> {
    private final ArrayList<ISubscriber<Message>> subscribers = new ArrayList<>();
    private Message msg;

    //Add more message
    public void generateMessage(Enum e){
        if(e.equals(ErrorType.NAME_CANNOT_BE_EMPTY)){
            msg = new Message("Name cannot be empty!", (ErrorType) e);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.NODE_CANNOT_BE_DELETED)){
            msg = new Message("ProjectExplorer cannot be deleted!", (ErrorType) e);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.NAME_EXISTS)){
            msg = new Message("Name already exist!", (ErrorType) e);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.NODE_CANNOT_BE_ADDED)){
            msg = new Message("Node not able to be added!", (ErrorType) e);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.CANNOT_ADD_TO_ROOM)){
            msg = new Message("Not possible to add node to room!", (ErrorType) e);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.NOTHING_SELECTED)){
            msg = new Message("Nothing is selected!", (ErrorType) e);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.CANNOT_EDIT_AUTHOR)){
            msg = new Message("Not possible to edit author!", (ErrorType) e);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.NODE_CANNOT_BE_RENAMED)){
            msg = new Message("Node cannot be renamed!", (ErrorType) e);
            notifySubscribers(msg);
        }

    }
    @Override
    public void addSubscriber(ISubscriber<Message> subscriber) {
        if(!subscribers.contains(subscriber) && subscriber != null){
            subscribers.add((ISubscriber<Message>) subscriber);
        }
    }

    @Override
    public void removeSubscriber(ISubscriber<Message> subscriber) {
        if(subscribers.contains(subscriber) && subscriber != null)
            subscribers.remove(subscriber);

    }

    @Override
    public void notifySubscribers(Message message) {
        for(ISubscriber<Message> subscriber : subscribers){
            subscriber.update(message);
        }
    }
}
