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
    public void paint(Graphics2D g,double scale,double oldScale) {
        AffineTransform originalTransform = g.getTransform();


        Dimension pixelDimensions = bed.getPixelDimensions();

        int width = (int) (pixelDimensions.getWidth() *scale);
        int height = (int) (pixelDimensions.getHeight() *scale);

        if(oldScale != 0){
            bed.setX((int) ((bed.getX()/oldScale)*scale));
            bed.setY((int) ((bed.getY()/oldScale)*scale));
        }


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
        double scale = roomView.getScale();


        double centerX = bed.getX() + (bed.getPixelDimensions().getWidth() * scale) / 2.0;
        double centerY = bed.getY() + (bed.getPixelDimensions().getHeight() * scale) / 2.0;


        AffineTransform transform = new AffineTransform();
        transform.rotate(Math.toRadians(-90 * bed.getRotation()), centerX, centerY);
        Point2D rotatedPoint = transform.transform(point, null);


        double bedX = bed.getX();
        double bedY = bed.getY();
        double bedWidth = bed.getPixelDimensions().getWidth() * scale;
        double bedHeight = bed.getPixelDimensions().getHeight() * scale;


        return rotatedPoint.getX() >= bedX && rotatedPoint.getY() >= bedY
                && rotatedPoint.getX() <= bedX + bedWidth
                && rotatedPoint.getY() <= bedY + bedHeight;
    }

}

