package raf.draft.dsw.state.states;

import raf.draft.dsw.command.commands.MoveCommand;
import raf.draft.dsw.core.ApplicationFramework;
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

        MoveCommand moveCommand = new MoveCommand(roomView,repInitialPositions);
        ApplicationFramework.getInstance().getCommandManager().addCommand(moveCommand);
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



}
