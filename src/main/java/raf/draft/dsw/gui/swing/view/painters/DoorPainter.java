package raf.draft.dsw.gui.swing.view.painters;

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
    public void paint(Graphics2D g, double zoom) {
        AffineTransform originalTransform = g.getTransform();

        double scaledX = door.getX() * zoom;
        double scaledY = door.getY() * zoom;
        double scaledWidth = door.getDimensions().getWidth() * zoom;
        double scaledHeight = door.getDimensions().getHeight() * zoom;

    }

    @Override
    public boolean elementAt(Point2D point, double zoom) {
        return false;
    }
}
