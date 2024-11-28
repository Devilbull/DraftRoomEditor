package raf.draft.dsw.model.structures.items;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Project;

import java.awt.*;

public class WashingMachine extends RoomItem {
    public WashingMachine(String name, DraftNode parent, Dimension dimensions, int rotation) {
        super(name, parent, dimensions, rotation);
    }

    @Override
    public <T> Project getProjectNode(T draftNode) {
        return null;
    }
}
