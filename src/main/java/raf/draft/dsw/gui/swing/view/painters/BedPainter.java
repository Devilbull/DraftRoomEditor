package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.model.structures.items.Bed;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class BedPainter extends RoomElementPainter {

    private Bed bed;

    public BedPainter(Bed bed) {
        roomItem = bed;
        this.bed = bed;
    }

    @Override
    public void paint(Graphics2D g, double scale, int offsetX, int offsetY) {
        AffineTransform originalTransform = g.getTransform();

        double scaledX = bed.getX() * scale;
        double scaledY = bed.getY() * scale;
        double scaledWidth = bed.getDimensions().getWidth() * scale;
        double scaledHeight = bed.getDimensions().getHeight() * scale;

        System.out.println("BedPainter: ");
        System.out.println("ScaledX: " + scaledX + ", ScaledY: " + scaledY);
        System.out.println("ScaledWidth: " + scaledWidth + ", ScaledHeight: " + scaledHeight);

        Rectangle2D bedRectangle = new Rectangle2D.Double(scaledX, scaledY, scaledWidth, scaledHeight);

        double pillowHeight = scaledHeight / 4;
        Rectangle2D pillowRectangle = new Rectangle2D.Double(scaledX, scaledY, scaledWidth, pillowHeight);

        g.rotate(Math.toRadians(bed.getRotation()), scaledX + scaledWidth / 2.0, scaledY + scaledHeight / 2.0);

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
    public boolean elementAt(Point2D point, double zoom) {
        double scaledX = bed.getX() * zoom;
        double scaledY = bed.getY() * zoom;
        double scaledWidth = bed.getDimensions().getWidth() * zoom;
        double scaledHeight = bed.getDimensions().getHeight() * zoom;

        Rectangle2D bedRectangle = new Rectangle2D.Double(scaledX, scaledY, scaledWidth, scaledHeight);

        AffineTransform transform = new AffineTransform();
        transform.rotate(Math.toRadians(bed.getRotation()), scaledX + scaledWidth / 2.0, scaledY + scaledHeight / 2.0);

        Shape rotatedBed = transform.createTransformedShape(bedRectangle);
        return rotatedBed.contains(point);
    }

    public void ensureWithinBounds(Dimension roomDimensions) {
        int maxX = roomDimensions.width - (int) bed.getDimensions().getWidth();
        int maxY = roomDimensions.height - (int) bed.getDimensions().getHeight();

        if (bed.getX() < 0) bed.setX(0);
        if (bed.getY() < 0) bed.setY(0);
        if (bed.getX() > maxX) bed.setX(maxX);
        if (bed.getY() > maxY) bed.setY(maxY);
    }


}
