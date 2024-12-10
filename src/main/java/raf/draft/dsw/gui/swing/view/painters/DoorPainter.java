package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.Door;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Dimension2D;
import java.awt.geom.Point2D;

public class DoorPainter extends RoomElementPainter{
    private Door door;

    public DoorPainter(Door door) {
        roomItem = door;
        this.door = door;
    }

    @Override
    public void paint(Graphics2D g, double scale) {

    }



    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        return false;
    }
}
