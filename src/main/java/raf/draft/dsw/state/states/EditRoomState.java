package raf.draft.dsw.state.states;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.sync.SyncEvent;
import raf.draft.dsw.state.State;

import java.awt.*;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;

public class EditRoomState implements State {
    @Override
    public void mouseClicked(Point2D position, RoomView roomView) {
       if(roomView.getRoom().getWidth() == 0){
           roomView.getRoom().showDimensionInputDialog();
           if(roomView.getRoom().getWidth() != 0) {
               roomView.setPreferredSize(new Dimension(
                       roomView.getRoom().getPixelDimensions().width,
                       roomView.getRoom().getPixelDimensions().height
               ));
               roomView.getTabbedPane().getProjectView().startSelectionState();
               SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD, (Room) roomView.getRoom());
               roomView.getRoom().notifySubscribers(syncEvent);
           }
       }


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
