package raf.draft.dsw.model.factory;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.items.RoomItem;

public class RoomItemFactory extends DraftNodeFactory{

    private RoomItem roomItem;

    RoomItemFactory(RoomItem roomItem) {
        this.roomItem = roomItem;
    }

    @Override
    protected DraftNode createInstance(String name, DraftNodeComposite parent) {
        return roomItem;
    }

    @Override
    protected String getBaseName() {
        return "New " + roomItem.getName();
    }


}
