package raf.draft.dsw.model.structures;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.sync.SyncEvent;

public class Building extends DraftNodeComposite {
    public Building(String name, DraftNode parent) {
        super(name, parent);
    }

    @Override
    public void addChild(DraftNode node) {
        if(node instanceof Room){
            getChildDraftNodes().add(node);
//            ((Project)(node.getParent().getParent())).makeChange();
            ((Project)(node.getParent().getParent())).notifySubscribers(new SyncEvent(SyncEvent.EventType.RELOAD));
        }
        else{
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NODE_CANNOT_BE_ADDED);
        }
    }
}
