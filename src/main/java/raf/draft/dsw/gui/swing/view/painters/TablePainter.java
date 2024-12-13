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
    public void paint(Graphics2D g, double scale) {
        AffineTransform originalTransform = g.getTransform();

        Dimension pixelDimensions = table.getPixelDimensions();

        int width = (int) (pixelDimensions.getWidth() * scale);
        int height = (int) (pixelDimensions.getHeight() * scale);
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

        Point2D tpPosition = new  Point2D.Double(table.getX(), table.getY());
        Dimension2D tpSize = table.getPixelDimensions();

        if(point.getX() >= tpPosition.getX() && point.getY() >= tpPosition.getY()
                && point.getX() <= tpPosition.getX()+(tpSize.getWidth()*scale)
                && point.getY() <= tpPosition.getY()+(tpSize.getHeight()*scale))
            return true;

        return false;
    }
}
