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

public class SelectState implements State {


    private Point2D startingPoint = null;
    private Point2D endingPoint = null;
    @Override
    public void mouseClicked(Point2D position, RoomView roomView) {

    }
    //Not done after we implement AddState we just need to add SelectedRoomItems and that is it
    @Override
    public void mousePressed(Point2D position, RoomView roomView) {
        unMarkSelectedElements(roomView);
        roomView.getSelectedElements().clear();

        for(RoomElementPainter rep : roomView.getPainters()){
            if(rep.elementAt(position, roomView)){
                roomView.selectElement(rep);
                System.out.println(rep.getRoomItem().getX() + " " + rep.getRoomItem().getY());
            }
        }
        markSelectedElements(roomView);
        startingPoint = position;

        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD, (Room) roomView.getRoom());
        roomView.getRoom().notifySubscribers(syncEvent);
    }

    @Override
    public void mouseDragged(Point2D startingPosition, RoomView roomView) {
        endingPoint = startingPosition;
        roomView.removeAllSelectionPainters();
        markSelectedElements(roomView);
        SelectionPainter selectionPainter = selectionMethod(startingPosition, roomView);;

        roomView.addPainter(selectionPainter);

        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD, (Room) roomView.getRoom());
        roomView.getRoom().notifySubscribers(syncEvent);
    }

    private SelectionPainter selectionMethod(Point2D startingPosition, RoomView roomView) {
        SelectionPainter selectionPainter = new SelectionPainter(startingPoint, endingPoint);
        for(RoomElementPainter rep : roomView.getPainters()){
            if(!(rep instanceof SelectionPainter)){
                Point2D point = new Point2D.Double(rep.getRoomItem().getX(), rep.getRoomItem().getY());
                Dimension size = rep.getRoomItem().getDimensions();
                if (rep.elementAt(startingPosition,roomView)
                        || selectionPainter.elementAt(point,roomView)
                        || selectionPainter.elementAt(new Point2D.Double(point.getX() + size.width, point.getY()),roomView)
                        || selectionPainter.elementAt(new Point2D.Double(point.getX(), point.getY() + size.height),roomView)
                        || selectionPainter.elementAt(new Point2D.Double(point.getX() + size.width, point.getY() + size.height),roomView)){
                    roomView.selectElement(rep);
                }
            }


        }
        return selectionPainter;
    }

    @Override
    public void mouseReleased(Point2D endingPosition, RoomView roomView) {
        endingPoint = endingPosition;
        SelectionPainter selectionPainter = selectionMethod(endingPoint, roomView);
        System.out.println(roomView.getSelectedElements().size());

        markSelectedElements(roomView);
        roomView.addPainter(selectionPainter);

        roomView.removeAllSelectionPainters();
        startingPoint = null;
        endingPoint = null;
        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD, (Room) roomView.getRoom());
        roomView.getRoom().notifySubscribers(syncEvent);
    }

    @Override
    public void mouseWheelMoved(Point2D position, RoomView roomView, MouseWheelEvent e) {

    }

    public void markSelectedElements(RoomView roomView) {
        for(RoomElementPainter rep : roomView.getSelectedElements()){
            if(!(rep instanceof SelectionPainter)){

                rep.getRoomItem().setColor(Color.BLUE);
            }
        }

    }
    public void unMarkSelectedElements(RoomView roomView){
        for(RoomElementPainter rep : roomView.getSelectedElements()){
            if(!(rep instanceof SelectionPainter)){
                System.out.println(rep.getRoomItem().getName());
                rep.getRoomItem().setColor(Color.BLACK);
            }
        }
    }


}