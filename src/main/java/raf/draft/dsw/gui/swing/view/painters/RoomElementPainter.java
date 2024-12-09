package raf.draft.dsw.gui.swing.view.painters;

import lombok.Getter;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.RoomItem;

import java.awt.*;
import java.awt.geom.Dimension2D;
import java.awt.geom.Point2D;
@Getter
public abstract class RoomElementPainter {

    protected RoomItem roomItem;
    public abstract void paint(Graphics2D g, double scale);

    public abstract boolean elementAt(Point2D point, RoomView roomView);
    public boolean isThereAnotherObject(Point2D point, RoomElementPainter painter, RoomView roomView) {

        // getScale
        double scale = roomView.getScale();

        Point2D bpPosition = new Point2D.Double(roomItem.getX(), roomItem.getY());
        Dimension2D bpSize = roomItem.getPixelDimensions();

        double newX = point.getX();
        double newY = point.getY();
        double newWidth = painter.roomItem.getPixelDimensions().getWidth() * scale;
        double newHeight = painter.roomItem.getPixelDimensions().getHeight() * scale;

        boolean intersects =
                newX < bpPosition.getX() + (bpSize.getWidth()*scale) &&
                        newX + newWidth > bpPosition.getX() &&
                        newY < bpPosition.getY() + (bpSize.getHeight()*scale) &&
                        newY + newHeight > bpPosition.getY();

        return intersects;
    }
}
