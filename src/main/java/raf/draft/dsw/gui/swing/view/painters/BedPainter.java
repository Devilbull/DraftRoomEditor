package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.items.Bed;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class BedPainter extends RoomElementPainter {

    private Bed bed;

    public BedPainter(Bed bed) {
        this.bed = bed;
    }

    @Override
    public void paint(Graphics2D g) {
        AffineTransform originalTransform = g.getTransform();

        int width = (int) bed.getDimensions().getWidth();
        int height = (int) bed.getDimensions().getHeight();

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
    public boolean elementAt(Point2D point) {
        Rectangle2D bedRectangle = new Rectangle2D.Double(bed.getX(), bed.getY(),
                bed.getDimensions().getWidth(), bed.getDimensions().getHeight());

        AffineTransform transform = new AffineTransform();
        transform.rotate(Math.toRadians(bed.getRotation()),
                bed.getX() + bed.getDimensions().getWidth() / 2.0,
                bed.getY() + bed.getDimensions().getHeight() / 2.0);

        Shape rotatedBed = transform.createTransformedShape(bedRectangle);
        return rotatedBed.contains(point);
    }
}

