package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.Bathtub;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class BathtubPainter extends RoomElementPainter{
    private Bathtub bathtub;

    public BathtubPainter(Bathtub bathtub) {
        roomItem = bathtub;
        this.bathtub = bathtub;
    }

    @Override
    public void paint(Graphics2D g, double scale) {
        AffineTransform originalTransform = g.getTransform();


        double scaledX = bathtub.getX() * scale;
        double scaledY = bathtub.getY() * scale;
        double scaledWidth = bathtub.getDimensions().getWidth() * scale;
        double scaledHeight = bathtub.getDimensions().getHeight() * scale;


        Rectangle2D bathtubRectangle = new Rectangle2D.Double(scaledX, scaledY, scaledWidth, scaledHeight);
        g.rotate(Math.toRadians(bathtub.getRotation()), scaledX + scaledWidth / 2.0, scaledY + scaledHeight / 2.0);
        g.setColor(Color.LIGHT_GRAY);
        g.fill(bathtubRectangle);

        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(2));
        g.draw(bathtubRectangle);

        double ellipseWidth = scaledWidth * 0.8;
        double ellipseHeight = scaledHeight * 0.8;
        double ellipseX = scaledX + (scaledWidth - ellipseWidth) / 2;
        double ellipseY = scaledY + (scaledHeight - ellipseHeight) / 2;


        g.setColor(Color.BLACK);
        g.drawOval((int) ellipseX, (int) ellipseY, (int) ellipseWidth, (int) ellipseHeight);


        g.setTransform(originalTransform);
    }


    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        return false;
    }
}
