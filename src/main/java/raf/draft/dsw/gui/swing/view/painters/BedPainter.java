package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.Bed;

import java.awt.*;
import java.awt.geom.*;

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

        g.rotate(Math.toRadians(90*(bed.getRotation())), bed.getX() + width / 2.0, bed.getY() + height / 2.0);

        g.setColor(Color.LIGHT_GRAY);
        g.fill(bedRectangle);

        g.setColor(bed.getColor());
        g.setStroke(new BasicStroke(2));
        g.draw(bedRectangle);

        g.setColor(Color.WHITE);
        g.fill(pillowRectangle);

        g.setColor(bed.getColor());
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

}

