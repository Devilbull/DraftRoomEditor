package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.Door;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;

public class DoorPainter extends RoomElementPainter{
    private Door door;

    public DoorPainter(Door door) {
        roomItem = door;
        this.door = door;
    }

    @Override
    public void paint(Graphics2D g, double scale) {
        AffineTransform originalTransform = g.getTransform();

        double scaledX = door.getX() * scale;
        double scaledY = door.getY() * scale;
        double scaledWidth = door.getDimensions().getWidth() * scale;
        double scaledHeight = door.getDimensions().getHeight() * scale;

    }



    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        return false;
    }
}
