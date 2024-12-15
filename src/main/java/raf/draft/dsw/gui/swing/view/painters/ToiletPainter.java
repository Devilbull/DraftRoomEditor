package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.Toilet;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Dimension2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class ToiletPainter extends RoomElementPainter {
    private Toilet toilet;

    public ToiletPainter(Toilet toilet) {
        roomItem = toilet;
        this.toilet = toilet;
    }

    @Override
    public void paint(Graphics2D g, double scale, double oldScale) {
        AffineTransform originalTransform = g.getTransform();

        Dimension pixelDimensions = toilet.getPixelDimensions();

        int width = (int) (pixelDimensions.getWidth() * scale);
        int height = (int) (pixelDimensions.getHeight() * scale);

        if (oldScale != 0) {
            toilet.setX((int) ((toilet.getX() / oldScale) * scale));
            toilet.setY((int) ((toilet.getY() / oldScale) * scale));
        }

        // Base
        int baseWidth = width;
        int baseHeight = (int) (height * 0.5);
        Rectangle2D base = new Rectangle2D.Double(toilet.getX(), toilet.getY() + (height - baseHeight), baseWidth, baseHeight);

        // Bowl
        int bowlWidth = (int) (width * 0.8);
        int bowlHeight = (int) (height * 0.4);
        int bowlX = toilet.getX() + (width - bowlWidth) / 2;
        int bowlY = toilet.getY() + (height - baseHeight - bowlHeight);
        Ellipse2D bowl = new Ellipse2D.Double(bowlX, bowlY, bowlWidth, bowlHeight);

        // Tank
        int tankWidth = (int) (width * 0.8);
        int tankHeight = (int) (height * 0.3);
        int tankX = toilet.getX() + (width - tankWidth) / 2;
        int tankY = toilet.getY();
        Rectangle2D tank = new Rectangle2D.Double(tankX, tankY, tankWidth, tankHeight);

        // Rotate and draw
        g.rotate(Math.toRadians(90 * toilet.getRotation()), toilet.getX() + width / 2.0, toilet.getY() + height / 2.0);

        // Draw tank
        g.setColor(Color.WHITE);
        g.fill(tank);
        g.setColor(roomItem.getColor());
        g.setStroke(new BasicStroke(2));
        g.draw(tank);

        // Draw bowl
        g.setColor(Color.WHITE);
        g.fill(bowl);
        g.setColor(roomItem.getColor());
        g.draw(bowl);

        // Draw base
        g.setColor(Color.LIGHT_GRAY);
        g.fill(base);
        g.setColor(roomItem.getColor());
        g.draw(base);

        g.setTransform(originalTransform);
    }

    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        double scale = roomView.getScale();

        double centerX = toilet.getX() + (toilet.getPixelDimensions().getWidth() * scale) / 2.0;
        double centerY = toilet.getY() + (toilet.getPixelDimensions().getHeight() * scale) / 2.0;

        AffineTransform transform = new AffineTransform();
        transform.rotate(Math.toRadians(-90 * toilet.getRotation()), centerX, centerY);
        Point2D rotatedPoint = transform.transform(point, null);

        double toiletX = toilet.getX();
        double toiletY = toilet.getY();
        double toiletWidth = toilet.getPixelDimensions().getWidth() * scale;
        double toiletHeight = toilet.getPixelDimensions().getHeight() * scale;

        return rotatedPoint.getX() >= toiletX && rotatedPoint.getY() >= toiletY
                && rotatedPoint.getX() <= toiletX + toiletWidth
                && rotatedPoint.getY() <= toiletY + toiletHeight;
    }
}
