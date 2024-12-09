package raf.draft.dsw.state.states;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.RoomElementPainter;
import raf.draft.dsw.gui.swing.view.painters.SelectionPainter;
import raf.draft.dsw.state.State;

import java.awt.*;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class MoveState implements State {
    private Point2D startingPoint = null;
    private Point2D endingPoint = null;
    private boolean moveBack = false;
    private ArrayList<Point2D> moveBackPoints = new ArrayList<>();

    @Override
    public void mouseClicked(Point2D position, RoomView roomView) { }

    @Override
    public void mousePressed(Point2D position, RoomView roomView) {
        roomView.popSelectionPainter();
        moveBackPoints.clear();
        for (RoomElementPainter rep : roomView.getSelectedElements()) {
            Point2D lastPosition = new Point2D.Double(rep.getRoomItem().getX(), rep.getRoomItem().getY());
            moveBackPoints.add(lastPosition);
        }
        startingPoint = position;
    }

    @Override
    public void mouseDragged(Point2D startingPosition, RoomView roomView) {
        iLikeToMoveIt(startingPosition, roomView, false);
        startingPoint = endingPoint;
    }

    @Override
    public void mouseReleased(Point2D endingPosition, RoomView roomView) {
        if (!moveBack) {
            iLikeToMoveIt(endingPosition, roomView, true);
        } else {
            for (int i = 0; i < moveBackPoints.size(); i++) {
                if (i < roomView.getSelectedElements().size()) {
                    RoomElementPainter painter = roomView.getSelectedElements().get(i);
                    painter.getRoomItem().setX((int) moveBackPoints.get(i).getX());
                    painter.getRoomItem().setY((int) moveBackPoints.get(i).getY());
                }
            }
        }
        moveBackPoints.clear();
        startingPoint = null;
        endingPoint = null;
        moveBack = false;
        System.out.println(roomView.getSelectedElements().size());
        roomView.getRoom().notifySubscribers(roomView.getRoom());
    }

    @Override
    public void mouseWheelMoved(Point2D position, RoomView roomView, MouseWheelEvent e) { }

    public void iLikeToMoveIt(Point2D endingPosition, RoomView roomView, boolean release) {
        endingPoint = endingPosition;
        Point2D change = new Point2D.Double(endingPoint.getX() - startingPoint.getX(), endingPoint.getY() - startingPoint.getY());

        ArrayList<RoomElementPainter> changedPainters = changeRoomItemCoordinates(change, roomView);

        if (moveBack && release) {
            for (int i = 0; i < moveBackPoints.size(); i++) {
                if (i < changedPainters.size()) {
                    changedPainters.get(i).getRoomItem().setX((int) moveBackPoints.get(i).getX());
                    changedPainters.get(i).getRoomItem().setY((int) moveBackPoints.get(i).getY());
                }
            }
        }

        roomView.getRoom().notifySubscribers(roomView.getRoom());
    }

    public ArrayList<RoomElementPainter> changeRoomItemCoordinates(Point2D change, RoomView roomView) {
        ArrayList<RoomElementPainter> changedPainters = roomView.getPainters();
        ArrayList<RoomElementPainter> selectedPainters = roomView.getSelectedElements();

        if (selectedPainters.isEmpty()) {
            for (RoomElementPainter rep : changedPainters) {
                if (!(rep instanceof SelectionPainter)) {
                    rep.getRoomItem().setX((int) (rep.getRoomItem().getX() + change.getX()));
                    rep.getRoomItem().setY((int) (rep.getRoomItem().getY() + change.getY()));
                }
            }
        } else {
            for (RoomElementPainter rep : selectedPainters) {
                if (!(rep instanceof SelectionPainter)) {
                    rep.getRoomItem().setX((int) (rep.getRoomItem().getX() + change.getX()));
                    rep.getRoomItem().setY((int) (rep.getRoomItem().getY() + change.getY()));
                }
            }
        }

        checkCollision(changedPainters, roomView);

        return changedPainters;
    }

    private void checkCollision(ArrayList<RoomElementPainter> changedPainters, RoomView roomView) {
        for (int i = 0; i < changedPainters.size(); i++) {
            RoomElementPainter rep = changedPainters.get(i);
            if (!(rep instanceof SelectionPainter)) {
                Rectangle r1 = new Rectangle(rep.getRoomItem().getX(), rep.getRoomItem().getY(),
                        rep.getRoomItem().getDimensions().width,
                        rep.getRoomItem().getDimensions().height);

                for (int j = 0; j < changedPainters.size(); j++) {
                    if (i == j) continue;
                    RoomElementPainter other = changedPainters.get(j);
                    if (!(other instanceof SelectionPainter)) {
                        Rectangle r2 = new Rectangle(other.getRoomItem().getX(), other.getRoomItem().getY(),
                                other.getRoomItem().getDimensions().width,
                                other.getRoomItem().getDimensions().height);

                        if (r1.intersects(r2) || !rep.ensureWithinBounds(new Point((int) r1.getX(), (int) r1.getY()),rep,roomView)) {
                            moveBack = true;
                            return;
                        }
                    }
                }
            }
        }
        if(changedPainters.size() == 1){
            RoomElementPainter rep = changedPainters.getFirst();
            Rectangle r1 = new Rectangle(rep.getRoomItem().getX(), rep.getRoomItem().getY(),
                    rep.getRoomItem().getDimensions().width,
                    rep.getRoomItem().getDimensions().height);
            if(!rep.ensureWithinBounds(new Point((int) r1.getX(), (int) r1.getY()),rep,roomView)){
                moveBack = true;
                return;
            }
        }
        moveBack = false;
    }


}
