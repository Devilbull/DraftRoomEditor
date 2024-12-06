package raf.draft.dsw.model.structures.items;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.nodes.DraftNode;

import java.awt.*;
@Getter
@Setter
public abstract class RoomItem extends DraftNode implements Prototype{
    //We need to add Location but will ask Dimitrije to make sure i do it right
    private int x, y;
    private Dimension dimensions;
    //goes from 0 to 3 clockwise
    private int rotation;
    public RoomItem(String name, DraftNode parent,int x,int y, Dimension dimensions, int rotation) {
        super(name, parent);
        this.x = x;
        this.y = y;
        this.dimensions = dimensions;
        this.rotation = rotation;
    }

    public abstract Prototype clone();
}
