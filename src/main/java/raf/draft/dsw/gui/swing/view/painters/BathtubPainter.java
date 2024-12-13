package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.Bathtub;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Dimension2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class BathtubPainter extends RoomElementPainter {
    private Bathtub bathtub;

    public BathtubPainter(Bathtub bathtub) {
        roomItem = bathtub;
        this.bathtub = bathtub;
    }

    @Override
    public void paint(Graphics2D g, double scale) {
        AffineTransform originalTransform = g.getTransform();


        Dimension pixelDimensions = bathtub.getPixelDimensions();

        int width = (int) (pixelDimensions.getWidth() *scale);
        int height = (int) (pixelDimensions.getHeight() *scale);


        Rectangle2D bathtubRectangle = new Rectangle2D.Double(bathtub.getX(), bathtub.getY(), width, height);
        g.rotate(Math.toRadians(90*bathtub.getRotation()), bathtub.getX() + width / 2.0, bathtub.getY() + height / 2.0);
        g.setColor(Color.LIGHT_GRAY);
        g.fill(bathtubRectangle);

        g.setColor(bathtub.getColor());
        g.setStroke(new BasicStroke(2));
        g.draw(bathtubRectangle);

        double ellipseWidth = width * 0.8;
        double ellipseHeight = height * 0.8;
        double ellipseX = bathtub.getX() + (width - ellipseWidth) / 2;
        double ellipseY = bathtub.getY() + (height - ellipseHeight) / 2;


        g.setColor(Color.BLACK);
        g.drawOval((int) ellipseX, (int) ellipseY, (int) ellipseWidth, (int) ellipseHeight);


        g.setTransform(originalTransform);
    }


    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        double scale = roomView.getScale();

        Point2D bpPosition = new  Point2D.Double(bathtub.getX(), bathtub.getY());
        Dimension2D bpSize = bathtub.getPixelDimensions();

        return point.getX() >= bpPosition.getX() && point.getY() >= bpPosition.getY()
                && point.getX() <= bpPosition.getX() + (bpSize.getWidth() * scale)
                && point.getY() <= bpPosition.getY() + (bpSize.getHeight() * scale);
    }
}
