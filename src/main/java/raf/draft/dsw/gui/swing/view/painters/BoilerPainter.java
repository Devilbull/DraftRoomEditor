package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.Boiler;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Dimension2D;
import java.awt.geom.Ellipse2D;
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


        Dimension pixelDimensions = boiler.getPixelDimensions();

        int width = (int) (pixelDimensions.getWidth() *scale);
        int height = (int) (pixelDimensions.getHeight() *scale);

        g.rotate(Math.toRadians(boiler.getRotation()), boiler.getX() + width / 2.0, boiler.getY() + height / 2.0);
        g.setColor(Color.WHITE);
        g.fillOval(boiler.getX(), boiler.getY(), width, height);


        g.setColor(boiler.getColor());
        g.drawOval(boiler.getX(), boiler.getY(), width, height);


        g.setColor(Color.RED);
        g.setColor(Color.RED);
        int xCenter =  (boiler.getX() + width / 2);
        int yCenter =  (boiler.getY() + height / 2);
        int size = Math.min( width,  height) / 4;

        g.drawLine(xCenter - size, yCenter - size, xCenter + size, yCenter + size);
        g.drawLine(xCenter + size, yCenter - size, xCenter - size, yCenter + size);


        g.setTransform(originalTransform);
    }


    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        double scale = roomView.getScale();

        double width = boiler.getPixelDimensions().getWidth() * scale;
        double height = boiler.getPixelDimensions().getHeight() * scale;

        Shape elipse = new Ellipse2D.Double(boiler.getX(), boiler.getY(), width, height);

        return elipse.contains(point);
    }
}
