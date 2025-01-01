package raf.draft.dsw.message.generator;

import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.message.MessageType;
import raf.draft.dsw.observer.IPublisher;
import raf.draft.dsw.observer.ISubscriber;

import java.util.ArrayList;

public class MessageGenerator implements IPublisher<Message> {
    private final ArrayList<ISubscriber<Message>> subscribers = new ArrayList<>();
    private Message msg;

    //Add more message
    public void generateMessage(Enum e){
        if(e.equals(ErrorType.NAME_CANNOT_BE_EMPTY)){
            msg = new Message(ErrorType.NAME_CANNOT_BE_EMPTY.name(), MessageType.WARNING);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.NODE_CANNOT_BE_DELETED)){
            msg = new Message(ErrorType.NODE_CANNOT_BE_DELETED.name(), MessageType.ERROR);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.NAME_EXISTS)){
            msg = new Message(ErrorType.NAME_EXISTS.name(), MessageType.WARNING);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.NODE_CANNOT_BE_ADDED)){
            msg = new Message(ErrorType.NODE_CANNOT_BE_ADDED.name(), MessageType.ERROR);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.CANNOT_ADD_TO_ROOM)){
            msg = new Message(ErrorType.CANNOT_ADD_TO_ROOM.name(), MessageType.ERROR);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.NOTHING_SELECTED)){
            msg = new Message(ErrorType.NOTHING_SELECTED.name(), MessageType.INFORMATION);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.CANNOT_EDIT_AUTHOR)){
            msg = new Message(ErrorType.CANNOT_EDIT_AUTHOR.name(), MessageType.WARNING);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.NODE_CANNOT_BE_RENAMED)){
            msg = new Message(ErrorType.NODE_CANNOT_BE_RENAMED.name(), MessageType.ERROR);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.SELECT_PROJECT)){
            msg = new Message(ErrorType.SELECT_PROJECT.name(), MessageType.ERROR);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.SELECT_ROOM)){
            msg = new Message(ErrorType.SELECT_ROOM.name(), MessageType.ERROR);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.FILE_ALREADY_EXISTS)){
            msg = new Message(ErrorType.FILE_ALREADY_EXISTS.name(), MessageType.ERROR);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.CANNOT_ORGANIZE_ROOM_TO_SELECTED_NODE)){
            msg = new Message(ErrorType.CANNOT_ORGANIZE_ROOM_TO_SELECTED_NODE.name(), MessageType.WARNING);
            notifySubscribers(msg);
        }
        if(e.equals(ErrorType.ROOM_NOT_INITIALIZE)){
            msg = new Message(ErrorType.ROOM_NOT_INITIALIZE.name(), MessageType.WARNING);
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
