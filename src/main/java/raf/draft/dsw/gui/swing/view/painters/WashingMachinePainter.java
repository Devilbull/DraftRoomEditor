package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.WashingMachine;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Dimension2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class WashingMachinePainter extends RoomElementPainter {
    private WashingMachine washingMachine;

    public WashingMachinePainter(WashingMachine washingMachine) {
        roomItem = washingMachine;
        this.washingMachine = washingMachine;
    }

    @Override
    public void paint(Graphics2D g, double scale, double oldScale) {
        AffineTransform originalTransform = g.getTransform();

        Dimension pixelDimensions = washingMachine.getPixelDimensions();

        int width = (int) (pixelDimensions.getWidth() * scale);
        int height = (int) (pixelDimensions.getHeight() * scale);

        if (oldScale != 0) {
            washingMachine.setX((int) ((washingMachine.getX() / oldScale) * scale));
            washingMachine.setY((int) ((washingMachine.getY() / oldScale) * scale));
        }

        Rectangle2D mainBody = new Rectangle2D.Double(washingMachine.getX(), washingMachine.getY(), width, height);

        g.rotate(Math.toRadians(90 * washingMachine.getRotation()), washingMachine.getX() + width / 2.0, washingMachine.getY() + height / 2.0);

        // Draw main body
        g.setColor(Color.LIGHT_GRAY);
        g.fill(mainBody);

        g.setColor(washingMachine.getColor());
        g.setStroke(new BasicStroke(2));
        g.draw(mainBody);

        // Draw circular door
        int doorDiameter = Math.min(width, height) / 2;
        int doorX = washingMachine.getX() + (width - doorDiameter) / 2;
        int doorY = washingMachine.getY() + (height - doorDiameter) / 2;
        g.setColor(Color.WHITE);
        g.fillOval(doorX, doorY, doorDiameter, doorDiameter);

        g.setColor(Color.BLACK);
        g.drawOval(doorX, doorY, doorDiameter, doorDiameter);

        // Draw control panel
        int panelWidth = (int) (width * 0.3);
        int panelHeight = (int) (height * 0.2);
        int panelX = washingMachine.getX() + width - panelWidth - 5;
        int panelY = washingMachine.getY() + 5;

        g.setColor(Color.DARK_GRAY);
        g.fillRect(panelX, panelY, panelWidth, panelHeight);

        g.setColor(Color.BLACK);
        g.drawRect(panelX, panelY, panelWidth, panelHeight);

        g.setTransform(originalTransform);
    }

    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        double scale = roomView.getScale();

        double centerX = washingMachine.getX() + (washingMachine.getPixelDimensions().getWidth() * scale) / 2.0;
        double centerY = washingMachine.getY() + (washingMachine.getPixelDimensions().getHeight() * scale) / 2.0;

        AffineTransform transform = new AffineTransform();
        transform.rotate(Math.toRadians(-90 * washingMachine.getRotation()), centerX, centerY);
        Point2D rotatedPoint = transform.transform(point, null);

        double machineX = washingMachine.getX();
        double machineY = washingMachine.getY();
        double machineWidth = washingMachine.getPixelDimensions().getWidth() * scale;
        double machineHeight = washingMachine.getPixelDimensions().getHeight() * scale;

        return rotatedPoint.getX() >= machineX && rotatedPoint.getY() >= machineY
                && rotatedPoint.getX() <= machineX + machineWidth
                && rotatedPoint.getY() <= machineY + machineHeight;
    }
}
