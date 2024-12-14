package raf.draft.dsw.state.states;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.RoomElementPainter;
import raf.draft.dsw.gui.swing.view.painters.SelectionPainter;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.sync.SyncEvent;
import raf.draft.dsw.state.State;

import java.awt.*;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.HashMap;
import java.util.Map;

public class MoveState implements State {
    private Point2D previousPoint = null;
    private final Map<RoomElementPainter, Point2D> repInitialPositions = new HashMap<>();

    @Override
    public void mouseClicked(Point2D position, RoomView roomView) { }

    @Override
    public void mousePressed(Point2D position, RoomView roomView) {
        repInitialPositions.clear();
        for (RoomElementPainter rep : roomView.getSelectedElements()) {
            Point2D currentPosition = new Point2D.Double(rep.getRoomItem().getX(), rep.getRoomItem().getY());
            repInitialPositions.put(rep, currentPosition);
        }
        previousPoint = position;
    }

    @Override
    public void mouseDragged(Point2D startingPosition, RoomView roomView) {
        if (previousPoint == null) return;


        Point2D point = new Point2D.Double(startingPosition.getX() - previousPoint.getX(), startingPosition.getY() - previousPoint.getY());
        iLikeToMoveIt(point, roomView);


        previousPoint = startingPosition;
    }

    @Override
    public void mouseReleased(Point2D endingPosition, RoomView roomView) {
        handleCollision(roomView);
        repInitialPositions.clear();
        previousPoint = null;
        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD, (Room) roomView.getRoom());
        roomView.getRoom().notifySubscribers(syncEvent);
    }

    @Override
    public void mouseWheelMoved(Point2D position, RoomView roomView, MouseWheelEvent e) { }


    private void iLikeToMoveIt(Point2D point, RoomView roomView) {
        for (RoomElementPainter rep : roomView.getSelectedElements()) {
            int newX = (int) (rep.getRoomItem().getX() + point.getX());
            int newY = (int) (rep.getRoomItem().getY() + point.getY());
            rep.getRoomItem().setX(newX);
            rep.getRoomItem().setY(newY);
        }
        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD, (Room) roomView.getRoom());
        roomView.getRoom().notifySubscribers(syncEvent);
    }


    private void handleCollision(RoomView roomView) {
        for (RoomElementPainter rep : roomView.getSelectedElements()) {
            if (checkCollision(rep, roomView) ||
                    !rep.ensureWithinBounds(new Point(rep.getRoomItem().getX(), rep.getRoomItem().getY()), rep.getRoomItem().getPixelDimensions(), roomView)) {
                moveBackToInitialPosition(rep);
            }
        }
    }


    private boolean checkCollision(RoomElementPainter currentPainter, RoomView roomView) {

        double scale = roomView.getScale();

        Rectangle r1 = new Rectangle(currentPainter.getRoomItem().getX(), currentPainter.getRoomItem().getY(),
                (int) (currentPainter.getRoomItem().getPixelDimensions().width * scale), (int) (currentPainter.getRoomItem().getPixelDimensions().height * scale));

        for (RoomElementPainter rep : roomView.getPainters()) {
            if (currentPainter == rep || rep instanceof SelectionPainter) continue;

            Rectangle2D r2 = new Rectangle2D.Double(rep.getRoomItem().getX(), rep.getRoomItem().getY(),
                    (int) (rep.getRoomItem().getPixelDimensions().width * scale), (int) (rep.getRoomItem().getPixelDimensions().height * scale));

            if (r1.intersects(r2)) {
                return true;
            }
        }
        return false;
    }


    private void moveBackToInitialPosition(RoomElementPainter painter) {
        Point2D initialPosition = repInitialPositions.get(painter);
        if (initialPosition != null) {
            painter.getRoomItem().setX((int) initialPosition.getX());
            painter.getRoomItem().setY((int) initialPosition.getY());
        }
    }
}
