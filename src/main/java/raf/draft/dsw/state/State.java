package raf.draft.dsw.state;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;

import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;

public interface State {
    void mouseClicked(Point2D position, RoomView roomView);
    void mousePressed(Point2D position, RoomView roomView);
    void mouseDragged(Point2D startingPosition, RoomView roomView);
    void mouseReleased(Point2D endingPosition, RoomView roomView);
    void mouseWheelMoved(Point2D position, RoomView roomView, MouseWheelEvent e);
}
