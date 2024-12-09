package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.Bed;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Dimension2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class BedPainter extends RoomElementPainter {

    private Bed bed;

    public BedPainter(Bed bed) {
        roomItem = bed;
        this.bed = bed;
    }

    @Override
    public void paint(Graphics2D g,double scale) {
        AffineTransform originalTransform = g.getTransform();
        Dimension pixelDimensions = bed.getPixelDimensions();

        int width = (int) (pixelDimensions.getWidth() *scale);
        int height = (int) (pixelDimensions.getHeight() *scale);

        Rectangle2D bedRectangle = new Rectangle2D.Double(bed.getX(), bed.getY(), width, height);

        int pillowHeight = height / 4;
        Rectangle2D pillowRectangle = new Rectangle2D.Double(bed.getX(), bed.getY(), width, pillowHeight);

        g.rotate(Math.toRadians(bed.getRotation()), bed.getX() + width / 2.0, bed.getY() + height / 2.0);

        g.setColor(Color.LIGHT_GRAY);
        g.fill(bedRectangle);

        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(2));
        g.draw(bedRectangle);

        g.setColor(Color.WHITE);
        g.fill(pillowRectangle);

        g.setColor(Color.BLACK);
        g.draw(pillowRectangle);

        g.setTransform(originalTransform);
    }

    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {

        // getScale
        double scale = roomView.getScale();

        Point2D bpPosition = new  Point2D.Double(bed.getX(), bed.getY());
        Dimension2D bpSize = bed.getPixelDimensions();

        if(point.getX() >= bpPosition.getX() && point.getY() >= bpPosition.getY()
                && point.getX() <= bpPosition.getX()+(bpSize.getWidth()*scale)
                && point.getY() <= bpPosition.getY()+(bpSize.getHeight()*scale))
            return true;

        return false;
    }

    public void ensureWithinBounds(Dimension roomDimensions) {
        int maxX = roomDimensions.width - (int) bed.getPixelDimensions().getWidth();
        int maxY = roomDimensions.height - (int) bed.getPixelDimensions().getHeight();

        if (bed.getX() < 0) bed.setX(0);
        if (bed.getY() < 0) bed.setY(0);
        if (bed.getX() > maxX) bed.setX(maxX);
        if (bed.getY() > maxY) bed.setY(maxY);
    }
}

