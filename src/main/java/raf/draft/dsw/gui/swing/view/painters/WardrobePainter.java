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
    public void paint(Graphics2D g, double scale,double oldScale) {
        AffineTransform originalTransform = g.getTransform();


        Dimension pixelDimensions = wardrobe.getPixelDimensions();

        int width = (int) (pixelDimensions.getWidth() *scale);
        int height = (int) (pixelDimensions.getHeight() *scale);

        if(oldScale != 0){
            wardrobe.setX((int) ((wardrobe.getX()/oldScale)*scale));
            wardrobe.setY((int) ((wardrobe.getY()/oldScale)*scale));
        }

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


        double centerX = wardrobe.getX() + (wardrobe.getPixelDimensions().getWidth() * scale) / 2.0;
        double centerY = wardrobe.getY() + (wardrobe.getPixelDimensions().getHeight() * scale) / 2.0;


        AffineTransform transform = new AffineTransform();
        transform.rotate(Math.toRadians(-90 * wardrobe.getRotation()), centerX, centerY);
        Point2D rotatedPoint = transform.transform(point, null);


        double wardrobeX = wardrobe.getX();
        double wardrobeY = wardrobe.getY();
        double wardrobeWidth = wardrobe.getPixelDimensions().getWidth() * scale;
        double wardrobeHeight = wardrobe.getPixelDimensions().getHeight() * scale;


        return rotatedPoint.getX() >= wardrobeX && rotatedPoint.getY() >= wardrobeY
                && rotatedPoint.getX() <= wardrobeX + wardrobeWidth
                && rotatedPoint.getY() <= wardrobeY + wardrobeHeight;
    }
}
