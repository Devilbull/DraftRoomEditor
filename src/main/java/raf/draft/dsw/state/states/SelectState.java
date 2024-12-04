package raf.draft.dsw.state.states;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.SelectionPainter;
import raf.draft.dsw.observer.IPublisher;
import raf.draft.dsw.observer.ISubscriber;
import raf.draft.dsw.state.State;

import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

public class SelectState implements State, IPublisher {
    private final List<ISubscriber> subscribers = new ArrayList<>();

    private Point2D startingPoint = null;
    private Point2D endingPoint = null;
    @Override
    public void mouseClicked(Point2D position, RoomView roomView) {

    }
    //Not done after we implement AddState we just need to add SelectedRoomItems and that is it
    @Override
    public void mousePressed(Point2D position, RoomView roomView) {
            startingPoint = position;

            roomView.getRoom().notifySubscribers(roomView.getRoom());
    }

    @Override
    public void mouseDragged(Point2D startingPosition, RoomView roomView) {
            endingPoint = startingPosition;
            SelectionPainter selectionPainter = new SelectionPainter(startingPoint, endingPoint);

            roomView.clearPainters();
            roomView.addPainter(selectionPainter);

            roomView.getRoom().notifySubscribers(roomView.getRoom());
    }

    @Override
    public void mouseReleased(Point2D endingPosition, RoomView roomView) {
        endingPoint = endingPosition;
        SelectionPainter selectionPainter = new SelectionPainter(startingPoint, endingPoint);

        roomView.clearPainters();
        roomView.addPainter(selectionPainter);


        startingPoint = null;
        endingPoint = null;
        roomView.getRoom().notifySubscribers(roomView.getRoom());
    }

    @Override
    public void mouseWheelMoved(Point2D position, RoomView roomView, MouseWheelEvent e) {

    }

    public void addSubscriber(ISubscriber subscriber) {
        this.subscribers.add(subscriber);
    }

    @Override
    public void removeSubscriber(ISubscriber subscriber) {
        this.subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers(Object notification) {
        for (ISubscriber subscriber : this.subscribers)
            subscriber.update(notification);
    }
}
