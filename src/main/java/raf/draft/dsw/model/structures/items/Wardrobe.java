package raf.draft.dsw.model.structures.items;

import raf.draft.dsw.model.nodes.DraftNode;

import java.awt.*;

public class Wardrobe extends RoomItem implements Prototype{
    public Wardrobe(String name, DraftNode parent, int x, int y, Dimension dimensions, int rotation) {
        super(name, parent, x, y, dimensions, rotation);
    }

    @Override
    public Prototype clone() {
        return new Wardrobe(getName(), getParent(), getX(), getY(), getDimensions(), getRotation());
    }
}
