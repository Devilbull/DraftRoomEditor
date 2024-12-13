package raf.draft.dsw.model.nodes;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.items.RoomItem;
import raf.draft.dsw.model.sync.SyncEvent;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter

public abstract class DraftNodeComposite extends DraftNode {

    private List<DraftNode> childDraftNodes = new ArrayList<DraftNode>();

    public DraftNodeComposite(String name, DraftNode parent) {
        super(name, parent);
        this.childDraftNodes = new ArrayList<>();
    }

    public DraftNodeComposite(String name, DraftNode parent, List<DraftNode> children) {
        super(name, parent);
        this.childDraftNodes = children;
    }

    public abstract void addChild(DraftNode node);

    public void removeChild(DraftNode node, DraftNodeComposite parent) {
        // Check if the node is composite, meaning it can have child nodes
        if (node instanceof DraftNodeComposite) {
            DraftNodeComposite compositeNode = (DraftNodeComposite) node;

            // Create a copy of the child nodes list to avoid ConcurrentModificationException
            for (DraftNode child : new ArrayList<>(compositeNode.getChildDraftNodes())) {
                compositeNode.removeChild(child, compositeNode);  // Recursive call to delete child nodes
            }
        }

        // Remove the child itself from the parent's child list
        childDraftNodes.remove(node);

        // updating right part of App by Observer pattern
        SyncEvent syncEvent;
        if (node instanceof Project) {
            syncEvent = new SyncEvent(SyncEvent.EventType.CLEAR);
            ((Project) node).notifySubscribers(syncEvent);
        } else if (node instanceof Building) {

        } else if (node instanceof Room) {
            syncEvent = new SyncEvent(SyncEvent.EventType.REMOVE_ROOM, (Room) node);
            if (parent instanceof Project) {
                ((Project) parent).notifySubscribers(syncEvent);
            } else if (parent instanceof Building) {
                ((Project) parent.getParent()).notifySubscribers(syncEvent);
            }
        } else if (node instanceof RoomItem) {
            syncEvent = new SyncEvent(SyncEvent.EventType.REMOVE_ROOM_ITEM, (RoomItem) node);
            ((Room) parent).notifySubscribers(syncEvent);
        }
//        else {
//            syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD);
//        }
//
//
//        if (parent instanceof Project) {
//            ((Project) parent).notifySubscribers(syncEvent);
//        } else if (parent instanceof Building) {
//            ((Project) parent.getParent()).notifySubscribers(syncEvent);
//        } else if (parent instanceof Room) {
//            ((Room) parent).notifySubscribers((Room) parent);
//        } else if (parent instanceof ProjectExplorer) {
//            ((Project) node).notifySubscribers(syncEvent);
//        }
    }

    public void rename(DraftNode draftNode, String[] newValues) {
        if (draftNode.getName().equals("")) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NAME_CANNOT_BE_EMPTY);
            return;
        }

        if (draftNode instanceof Project project) {
            if (newValues[1] != null && newValues[2] != null) {
                project.setAuthor(newValues[1]);
                project.setResource_path(newValues[2]);
            }
        }
        draftNode.setName(newValues[0]);

        // updating right part of App by Observer pattern
        if (draftNode instanceof Project) {
            ((Project) draftNode).notifySubscribers(new SyncEvent(SyncEvent.EventType.RELOAD));
        } else if (draftNode instanceof Room) {
            SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD, (Room) draftNode);
            ((Room) draftNode).notifySubscribers(syncEvent);
        }

    }

    public DraftNode getChildByName(String name) {
        for (DraftNode child: this.getChildDraftNodes()) {
            if (name.equals(child.getName())) {
                return child;
            }
        }
        return null;
    }

}
