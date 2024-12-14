package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.RoomItem;

import java.awt.*;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class ResizePainter extends RoomElementPainter {

    private RoomItem selectedElement;
    public Rectangle2D[] points;

    public ResizePainter(RoomElementPainter rep, double scale) {

        double x = rep.getRoomItem().getX();
        double y = rep.getRoomItem().getY();
        double width = rep.getRoomItem().getPixelDimensions().getWidth() * scale;
        double height = rep.getRoomItem().getPixelDimensions().getHeight() * scale;

        int SIZE = 8;
        //Below are 3 points, points[0] and [1] and top-left and bottom-right of the shape.
        // points[2] is the center of the shape
        Rectangle2D[] points = { new Rectangle2D.Double(x, y,SIZE, SIZE),
                new Rectangle2D.Double(x + width, y + height ,SIZE, SIZE),
                new Rectangle2D.Double(x + width / 2, y + height / 2,SIZE, SIZE)};

        this.selectedElement = rep.roomItem;
        this.points = points;
    }

    @Override
    public void paint(Graphics2D g, double scale,double zoom) {

        for (int i = 0; i < points.length; i++) {
            g.fill(points[i]);
        }

    }

    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        return false;
    }
}
