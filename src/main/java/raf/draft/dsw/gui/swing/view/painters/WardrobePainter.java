package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.Wardrobe;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Dimension2D;
import java.awt.geom.Point2D;

public class WardrobePainter extends RoomElementPainter {
    private Wardrobe wardrobe;

    public WardrobePainter(Wardrobe wardrobe) {
        roomItem = wardrobe;
        this.wardrobe = wardrobe;
    }

    @Override
    public void paint(Graphics2D g, double scale) {
        AffineTransform originalTransform = g.getTransform();


        Dimension pixelDimensions = wardrobe.getPixelDimensions();

        int width = (int) (pixelDimensions.getWidth() *scale);
        int height = (int) (pixelDimensions.getHeight() *scale);

        g.rotate(Math.toRadians(90*wardrobe.getRotation()), wardrobe.getX() + width / 2.0, wardrobe.getY() + height / 2.0);
        g.setColor(wardrobe.getColor());
        g.drawRect(wardrobe.getX(), wardrobe.getY(), width, height);

        //line in mid
        int centerX = wardrobe.getX() + width / 2;
        g.drawLine(centerX, wardrobe.getY(), centerX, wardrobe.getY() + height);

        //point
        int dotRadius = 2;
        int dotDiameter = dotRadius * 2;

        //pointLeft
        int dot1X = wardrobe.getX() + (width / 4) - dotRadius;
        int dot1Y = wardrobe.getY() + (height / 2) - dotRadius;
        g.fillOval(dot1X, dot1Y, dotDiameter, dotDiameter);

        //pointRight
        int dot2X = wardrobe.getX() + (3 * width / 4) - dotRadius;
        int dot2Y = wardrobe.getY() + (height / 2) - dotRadius;
        g.fillOval(dot2X, dot2Y, dotDiameter, dotDiameter);

        g.setTransform(originalTransform);
    }


    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        double scale = roomView.getScale();

        Point2D wpPosition = new  Point2D.Double(wardrobe.getX(), wardrobe.getY());
        Dimension2D wpSize = wardrobe.getPixelDimensions();

        return point.getX() >= wpPosition.getX() && point.getY() >= wpPosition.getY()
                && point.getX() <= wpPosition.getX() + (wpSize.getWidth() * scale)
                && point.getY() <= wpPosition.getY() + (wpSize.getHeight() * scale);
    }
}
