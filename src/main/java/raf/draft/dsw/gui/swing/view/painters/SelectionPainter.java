package raf.draft.dsw.gui.swing.view.painters;

import lombok.Getter;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;

import java.awt.*;
import java.awt.geom.Dimension2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
@Getter
public class SelectionPainter extends RoomElementPainter {
    protected Shape shape;
    private Point2D startPoint;
    private Dimension2D dimension;

    public SelectionPainter(Point2D startPoint, Point2D endPoint) {

        double minX = Math.min(startPoint.getX(), endPoint.getX());
        double minY = Math.min(startPoint.getY(), endPoint.getY());
        double maxX = Math.max(startPoint.getX(), endPoint.getX());
        double maxY = Math.max(startPoint.getY(), endPoint.getY());


        this.startPoint = new Point2D.Double(minX, minY);
        this.dimension = new java.awt.Dimension((int) (maxX - minX), (int) (maxY - minY));


        this.shape = new Rectangle2D.Double(minX, minY, maxX - minX, maxY - minY);
    }


    @Override
    public void paint(Graphics2D g, double scale,double zoom) {
        float[] dashPattern = {5, 5};
        g.setStroke(new BasicStroke(2, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND,
                1.0f, dashPattern, 0));

        g.draw(shape);
    }


    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        if (point.getX() >= this.startPoint.getX()
                && point.getY() >= this.startPoint.getY()
                && point.getX() <= this.startPoint.getX() + this.dimension.getWidth()
                && point.getY() <= this.startPoint.getY() + this.dimension.getHeight())
            return true;
        return false;
    }

    public Rectangle2D getRectangle() {
        return new Rectangle2D.Double(this.getStartPoint().getX(), this.getStartPoint().getY(), this.getDimension().getWidth(), this.getDimension().getHeight());
    }

}
