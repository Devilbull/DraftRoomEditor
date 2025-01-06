package raf.draft.dsw.command.commands;

import raf.draft.dsw.command.AbstractCommand;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.RoomElementPainter;
import raf.draft.dsw.gui.swing.view.painters.SelectionPainter;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.sync.SyncEvent;

import java.awt.*;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.HashMap;
import java.util.Map;

public class MoveCommand extends AbstractCommand {
    private RoomView roomView;
    private final Map<RoomElementPainter, Point2D> initialPositions;
    private final Map<RoomElementPainter, Point2D> finalPositions = new HashMap<>();
    private Map<RoomElementPainter,Point2D> ogPositions = new HashMap<>();

    public MoveCommand(RoomView roomView, Map<RoomElementPainter, Point2D> initialPositions) {
        this.roomView = roomView;
        this.initialPositions = initialPositions;
    }

    @Override
    public void doCommand() {

        if(finalPositions.isEmpty()) {
            for (RoomElementPainter rep : initialPositions.keySet()) {
                ogPositions.put(rep, initialPositions.get(rep));
                Point2D currentPosition = new Point2D.Double(rep.getRoomItem().getX(), rep.getRoomItem().getY());
                finalPositions.put(rep, currentPosition);

                handleCollision(roomView);
            }
        }else{
            for(RoomElementPainter rep : ogPositions.keySet()) {
                Point2D initialPosition = finalPositions.get(rep);
                if (initialPosition != null) {
                    rep.getRoomItem().setX((int) initialPosition.getX());
                    rep.getRoomItem().setY((int) initialPosition.getY());
                }

            }
        }

        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD, (Room) roomView.getRoom());
        roomView.getRoom().notifySubscribers(syncEvent);

    }

    @Override
    public void undoCommand() {

        for(RoomElementPainter rep : finalPositions.keySet()) {
            Point2D initialPosition = ogPositions.get(rep);
            rep.getRoomItem().setColor(Color.BLACK);
            if (initialPosition != null) {
                rep.getRoomItem().setX((int) initialPosition.getX());
                rep.getRoomItem().setY((int) initialPosition.getY());
            }

        }
        roomView.getSelectedElements().clear();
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
        Point2D initialPosition = initialPositions.get(painter);
        if (initialPosition != null) {
            painter.getRoomItem().setX((int) initialPosition.getX());
            painter.getRoomItem().setY((int) initialPosition.getY());
        }
    }
}
