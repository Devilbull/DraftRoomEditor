package raf.draft.dsw.state.states;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.RoomElementPainter;
import raf.draft.dsw.gui.swing.view.painters.SelectionPainter;
import raf.draft.dsw.observer.IPublisher;
import raf.draft.dsw.observer.ISubscriber;
import raf.draft.dsw.state.State;

import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

public class SelectState implements State {


    private Point2D startingPoint = null;
    private Point2D endingPoint = null;
    @Override
    public void mouseClicked(Point2D position, RoomView roomView) {

    }
    //Not done after we implement AddState we just need to add SelectedRoomItems and that is it
    @Override
    public void mousePressed(Point2D position, RoomView roomView) {
        roomView.getSelectedElements().clear();
        System.out.println(position);
        for(RoomElementPainter rep : roomView.getPainters()){
            if(rep.elementAt(position,roomView.getScale())){
                roomView.selectElement(rep);

            }
        }
        /*
        System.out.println(roomView.getSelectedElements().size());
        System.out.println(roomView.getPainters().size());
        System.out.println(roomView.getSelectedElements().getFirst().getRoomItem().getX());*/
        startingPoint = position;


        roomView.getRoom().notifySubscribers(roomView.getRoom());
    }

    @Override
    public void mouseDragged(Point2D startingPosition, RoomView roomView) {
        /*endingPoint = startingPosition;
        roomView.removeAllSelectionPainters();
        SelectionPainter selectionPainter = new SelectionPainter(startingPoint, endingPoint);


        roomView.addPainter(selectionPainter);

        roomView.getRoom().notifySubscribers(roomView.getRoom());*/
    }

    @Override
    public void mouseReleased(Point2D endingPosition, RoomView roomView) {
        /*endingPoint = endingPosition;
        SelectionPainter selectionPainter = new SelectionPainter(startingPoint, endingPoint);


        roomView.addPainter(selectionPainter);

        roomView.removeAllSelectionPainters();
        startingPoint = null;
        endingPoint = null;
        roomView.getRoom().notifySubscribers(roomView.getRoom());*/
    }

    @Override
    public void mouseWheelMoved(Point2D position, RoomView roomView, MouseWheelEvent e) {

    }


}