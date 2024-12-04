package raf.draft.dsw.model.factory;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.items.RoomItem;

public class RoomItemFactory extends DraftNodeFactory{
    @Override
    protected DraftNode createInstance(String name, DraftNodeComposite parent) {

        return new RoomItem(name, parent);
    }

    @Override
    protected String getBaseName() {
        return "New Room";
    }


}
