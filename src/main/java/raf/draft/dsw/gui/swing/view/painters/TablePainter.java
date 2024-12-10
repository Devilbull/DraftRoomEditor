package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.Table;

import java.awt.*;
import java.awt.geom.AffineTransform;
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

        int width = (int) (pixelDimensions.getWidth() *scale);
        int height = (int) (pixelDimensions.getHeight() *scale);

        g.setColor(Color.BLACK);
        g.drawRect(table.getX(), table.getY(), width, height);

        //point
        int dotRadius = 2;
        int dotDiameter = dotRadius * 2;

        //pointLeft
        int dot1X = table.getX() + (width / 4) - dotRadius;
        int dot1Y = table.getY() + (height / 4) - dotRadius;
        g.fillOval(dot1X, dot1Y, dotDiameter, dotDiameter);

        //pointRight
        int dot2X = table.getX() + (3 * width / 4) - dotRadius;
        int dot2Y = table.getY() + (3*height / 4) - dotRadius;
        g.fillOval(dot2X, dot2Y, dotDiameter, dotDiameter);

        g.setTransform(originalTransform);

    }


    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        return false;
    }
}
