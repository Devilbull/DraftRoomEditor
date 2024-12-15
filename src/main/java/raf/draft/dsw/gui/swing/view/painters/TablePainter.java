package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.Table;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Dimension2D;
import java.awt.geom.Point2D;

public class TablePainter extends RoomElementPainter{
    private Table table;

    public TablePainter(Table table) {
        roomItem = table;
        this.table = table;
    }

    @Override
    public void paint(Graphics2D g, double scale,double oldScale) {
        AffineTransform originalTransform = g.getTransform();

        Dimension pixelDimensions = table.getPixelDimensions();

        int width = (int) (pixelDimensions.getWidth() * scale);
        int height = (int) (pixelDimensions.getHeight() * scale);

        if(oldScale != 0){
            table.setX((int) ((table.getX()/oldScale)*scale));
            table.setY((int) ((table.getY()/oldScale)*scale));
        }


        g.rotate(Math.toRadians(90*table.getRotation()), table.getX() + width / 2.0, table.getY() + height / 2.0);

        g.setColor(table.getColor());
        g.drawRect(table.getX(), table.getY(), width, height);

        // dot
        int dotRadius = 2;
        int dotDiameter = dotRadius * 2;


        // top left dot
        int dotTopLeftX = table.getX() + dotRadius;
        int dotTopLeftY = table.getY() + dotRadius;

        // top right dot
        int dotTopRightX = table.getX() + width - dotDiameter-2;
        int dotTopRightY = table.getY() + dotRadius;

        // bot left dot
        int dotBottomLeftX = table.getX() + dotRadius;
        int dotBottomLeftY = table.getY() + height - dotDiameter-2;

        // bot right dot
        int dotBottomRightX = table.getX() + width - dotDiameter-2;
        int dotBottomRightY = table.getY() + height - dotDiameter-2;


        g.fillOval(dotTopLeftX, dotTopLeftY, dotDiameter, dotDiameter);
        g.fillOval(dotTopRightX, dotTopRightY, dotDiameter, dotDiameter);
        g.fillOval(dotBottomLeftX, dotBottomLeftY, dotDiameter, dotDiameter);
        g.fillOval(dotBottomRightX, dotBottomRightY, dotDiameter, dotDiameter);

        g.setTransform(originalTransform);
    }

    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        double scale = roomView.getScale();


        double centerX = table.getX() + (table.getPixelDimensions().getWidth() * scale) / 2.0;
        double centerY = table.getY() + (table.getPixelDimensions().getHeight() * scale) / 2.0;


        AffineTransform transform = new AffineTransform();
        transform.rotate(Math.toRadians(-90 * table.getRotation()), centerX, centerY);
        Point2D rotatedPoint = transform.transform(point, null);


        double tableX = table.getX();
        double tableY = table.getY();
        double tableWidth = table.getPixelDimensions().getWidth() * scale;
        double tableHeight = table.getPixelDimensions().getHeight() * scale;


        return rotatedPoint.getX() >= tableX && rotatedPoint.getY() >= tableY
                && rotatedPoint.getX() <= tableX + tableWidth
                && rotatedPoint.getY() <= tableY + tableHeight;
    }
}
