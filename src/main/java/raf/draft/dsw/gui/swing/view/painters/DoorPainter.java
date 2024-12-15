package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.Door;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Path2D;
import java.awt.geom.Point2D;
import java.awt.geom.QuadCurve2D;

public class DoorPainter extends RoomElementPainter {
    private Door door;

    public DoorPainter(Door door) {
        roomItem = door;
        this.door = door;
    }

    @Override
    public void paint(Graphics2D g, double scale,double oldScale) {

        AffineTransform originalTransform = g.getTransform();


        Dimension pixelDimensions = door.getPixelDimensions();
        int width = (int) (pixelDimensions.getWidth() * scale);
        int height = (int) (pixelDimensions.getHeight() * scale);

        if(oldScale != 0){
            door.setX((int) ((door.getX()/oldScale)*scale));
            door.setY((int) ((door.getY()/oldScale)*scale));
        }


        g.rotate(Math.toRadians(90*door.getRotation()), door.getX() + width / 2.0, door.getY() + height / 2.0);

        int rightLine = door.getX() + width;

        g.setColor(door.getColor());
        g.drawLine(rightLine, door.getY(), rightLine, door.getY() + height);




        int ctrlX = (door.getX() + rightLine) / 2;
        int ctrlY = door.getY() + height - (int) (height * 0.8);


        QuadCurve2D curve = new QuadCurve2D.Float(door.getX(), door.getY() + height, ctrlX, ctrlY, rightLine, door.getY());
        g.setColor(door.getColor());
        g.draw(curve);


        g.setTransform(originalTransform);
    }



    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        double scale = roomView.getScale();
        Dimension pixelDimensions = door.getPixelDimensions();

        double width = pixelDimensions.getWidth() * scale;
        double height = pixelDimensions.getHeight() * scale;


        double centerX = door.getX() + width / 2.0;
        double centerY = door.getY() + height / 2.0;


        AffineTransform transform = new AffineTransform();
        transform.rotate(Math.toRadians(-90 * door.getRotation()), centerX, centerY);
        Point2D rotatedPoint = transform.transform(point, null);


        Path2D path = new Path2D.Double();
        path.moveTo(door.getX(), door.getY() + height);


        double ctrlX = (door.getX() + door.getX() + width) / 2.0;
        double ctrlY = door.getY() + height - (height * 0.8);
        path.quadTo(ctrlX, ctrlY, door.getX() + width, door.getY());


        path.lineTo(door.getX() + width, door.getY() + height);
        path.lineTo(door.getX(), door.getY() + height);
        path.closePath();


        return path.contains(rotatedPoint);
    }

}
