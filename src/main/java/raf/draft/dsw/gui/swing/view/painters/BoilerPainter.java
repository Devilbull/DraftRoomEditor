package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.Boiler;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;

public class BoilerPainter extends RoomElementPainter{
    private Boiler boiler;

    public BoilerPainter(Boiler boiler) {
        roomItem = boiler;
        this.boiler = boiler;
    }

    @Override
    public void paint(Graphics2D g, double scale) {
        AffineTransform originalTransform = g.getTransform();


        double scaledX = boiler.getX() * scale;
        double scaledY = boiler.getY() * scale;
        double scaledWidth = boiler.getDimensions().getWidth() * scale;
        double scaledHeight = boiler.getDimensions().getHeight() * scale;

        g.rotate(Math.toRadians(boiler.getRotation()), scaledX + scaledWidth / 2.0, scaledY + scaledHeight / 2.0);
        g.setColor(Color.WHITE);
        g.fillOval((int) scaledX, (int) scaledY, (int) scaledWidth, (int) scaledHeight);


        g.setColor(Color.BLACK);
        g.drawOval((int) scaledX, (int) scaledY, (int) scaledWidth, (int) scaledHeight);


        g.setColor(Color.RED);
        int xCenter = (int) (scaledX + scaledWidth / 2);
        int yCenter = (int) (scaledY + scaledHeight / 2);


        int size = Math.min((int) scaledWidth, (int) scaledHeight) / 4;


        g.drawLine(xCenter - size, yCenter - size, xCenter + size, yCenter + size);
        g.drawLine(xCenter + size, yCenter - size, xCenter - size, yCenter + size);


        g.setTransform(originalTransform);
    }


    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        return false;
    }
}
