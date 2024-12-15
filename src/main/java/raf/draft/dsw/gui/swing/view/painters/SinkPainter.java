package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.Sink;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;

public class SinkPainter extends RoomElementPainter {
    private Sink sink;

    public SinkPainter(Sink sink) {
        roomItem = sink;
        this.sink = sink;
    }

    @Override
    public void paint(Graphics2D g, double scale,double oldScale) {
        AffineTransform originalTransform = g.getTransform();

        Dimension pixelDimensions = sink.getPixelDimensions();

        int width = (int) (pixelDimensions.getWidth() * scale);
        int height = (int) (pixelDimensions.getHeight() * scale);

        if(oldScale != 0){
            sink.setX((int) ((sink.getX()/oldScale)*scale));
            sink.setY((int) ((sink.getY()/oldScale)*scale));
        }

        g.rotate(Math.toRadians(90*sink.getRotation()), sink.getX() + width / 2.0, sink.getY() + height / 2.0);
        
        int x = sink.getX();
        int y = sink.getY();




        int x1 = x;                   // Top left
        int y1 = y;
        int x2 = x + width;           // top right
        int y2 = y;
        int x3 = x + width / 2;       // bot center
        int y3 = y + height;

        int dotRadius = 3;
        int dotDiameter = dotRadius * 2;
        int x4 = (x1 + x2 + x3) / 3 - dotRadius;
        int y4 = (y1 + y2 + y3) / 3 - dotRadius;

        int[] xPoints = { x1, x2, x3 };
        int[] yPoints = { y1, y2, y3 };


        g.setColor(sink.getColor());
        g.drawPolygon(xPoints, yPoints, 3);
        g.setColor(Color.WHITE);
        g.fillPolygon(xPoints, yPoints, 3);
        g.setColor(Color.BLACK);
        g.fillOval(x4, y4, dotDiameter, dotDiameter);



        g.setTransform(originalTransform);
    }


    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        double scale = roomView.getScale();
        Dimension pixelDimensions = sink.getPixelDimensions();
        int width = (int) (pixelDimensions.getWidth() * scale);
        int height = (int) (pixelDimensions.getHeight() * scale);
        int x = sink.getX();
        int y = sink.getY();


        double centerX = x + width / 2.0;
        double centerY = y + height / 2.0;


        AffineTransform transform = new AffineTransform();
        transform.rotate(Math.toRadians(-90 * sink.getRotation()), centerX, centerY);
        Point2D rotatedPoint = transform.transform(point, null);


        int x1 = x;
        int y1 = y;
        int x2 = x + width;
        int y2 = y;
        int x3 = x + width / 2;
        int y3 = y + height;

        int[] xPoints = { x1, x2, x3 };
        int[] yPoints = { y1, y2, y3 };
        Shape triangle = new Polygon(xPoints, yPoints, 3);


        return triangle.contains(rotatedPoint);
    }
}
