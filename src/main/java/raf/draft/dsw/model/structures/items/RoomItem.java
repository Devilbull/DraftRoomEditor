package raf.draft.dsw.model.structures.items;

import raf.draft.dsw.model.nodes.DraftNode;

import java.awt.*;

public abstract class RoomItem extends DraftNode {
    //We need to add Location but will ask Dimitrije to make sure i do it right
    //private Location
    private Dimension dimensions;
    //goes from 0 to 3 clockwise
    private int rotation;
    public RoomItem(String name, DraftNode parent, Dimension dimensions, int rotation) {
        super(name, parent);
        this.dimensions = dimensions;
        this.rotation = rotation;
    }
}
