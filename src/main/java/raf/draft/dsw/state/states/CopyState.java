package raf.draft.dsw.state.states;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.RoomElementPainter;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.sync.SyncEvent;
import raf.draft.dsw.state.State;

import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;

public class CopyState implements State {
    @Override
    public void mouseClicked(Point2D position, RoomView roomView) {
        for(RoomElementPainter rep : roomView.getPainters()){
            if(rep.elementAt(position,roomView) && !roomView.getClipboard().contains(rep.getRoomItem())){
                roomView.getClipboard().add(rep.getRoomItem());

            }
        }

        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD, (Room) roomView.getRoom());
        roomView.getRoom().notifySubscribers(syncEvent);
    }

    @Override
    public void mousePressed(Point2D position, RoomView roomView) {

    }

    @Override
    public void mouseDragged(Point2D startingPosition, RoomView roomView) {

    }

    @Override
    public void mouseReleased(Point2D endingPosition, RoomView roomView) {

    }

    @Override
    public void mouseWheelMoved(Point2D position, RoomView roomView, MouseWheelEvent e) {

    }
}
