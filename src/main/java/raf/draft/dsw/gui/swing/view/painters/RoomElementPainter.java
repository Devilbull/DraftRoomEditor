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

    public boolean ensureWithinBounds(Point2D point, RoomElementPainter painter, RoomView roomView) {

        // Getting coordinates of room
        Dimension pixelDimensions = roomView.getRoom().getPixelDimensions();
        int panelWidth = roomView.getWidth();
        int panelHeight = roomView.getHeight();

        double scale = roomView.getScale();

        int scaledWidth = (int) (pixelDimensions.width * scale);
        int scaledHeight = (int) (pixelDimensions.height * scale);

        int roomX = (panelWidth - scaledWidth) / 2;
        int roomY = (panelHeight - scaledHeight) / 2;
        double roomWidth = pixelDimensions.getWidth() * scale;
        double roomHeight = pixelDimensions.getHeight() * scale;

        double objectX = point.getX();
        double objectY = point.getY();
        double objectWidth = painter.roomItem.getPixelDimensions().getWidth() * scale;
        double objectHeight = painter.roomItem.getPixelDimensions().getHeight() * scale;

        boolean withinBounds =
                objectX >= roomX &&
                        objectY >= roomY &&
                        objectX + objectWidth <= roomX + roomWidth &&
                        objectY + objectHeight <= roomY + roomHeight;

        return withinBounds;
    }
}
