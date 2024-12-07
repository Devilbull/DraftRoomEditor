package raf.draft.dsw.gui.swing.view.painters;

import lombok.Getter;
import raf.draft.dsw.model.structures.items.RoomItem;

import java.awt.*;
import java.awt.geom.Point2D;
@Getter
public abstract class RoomElementPainter {

    protected RoomItem roomItem;
    public abstract void paint(Graphics2D g, double scale, int offsetX, int offsetY);

    public abstract boolean elementAt(Point2D point, double zoom);
}
