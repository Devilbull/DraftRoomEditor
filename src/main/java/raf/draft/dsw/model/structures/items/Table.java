package raf.draft.dsw.model.structures.items;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Project;

import java.awt.*;

public class Table extends RoomItem{
    public Table(String name, DraftNode parent, Dimension dimensions, int rotation) {
        super(name, parent, dimensions, rotation);
    }

    @Override
    public <T> Project getProjectNode(T draftNode) {
        return null;
    }
}
