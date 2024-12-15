package raf.draft.dsw.state.states;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.state.State;

import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;

public class ZoomState implements State {
    @Override
    public void mouseClicked(Point2D position, RoomView roomView) {
        roomView.setZoomPoint(position);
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
        roomView.setZoomPoint(position);
        System.out.println(position);
        if (e.getWheelRotation() == -1)
            roomView.zoomIn();
        else if (e.getWheelRotation() == 1)
            roomView.zoomOut();


    }
}
