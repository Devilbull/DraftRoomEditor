package raf.draft.dsw.model.structures.items;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Project;

import java.awt.*;

public class Table extends RoomItem{
    public Table(String name, DraftNode parent, int x, int y, Dimension dimensions, int rotation) {
        super(name, parent, x, y, dimensions, rotation);
    }

    @Override
    public <T> Project getProjectNode(T draftNode) {
        return null;
    }

    @Override
    public Prototype clone() {
        return new Table(this.getName(), this.getParent(), this.getX(), this.getY(), this.getDimensions(), this.getRotation());
    }
}
