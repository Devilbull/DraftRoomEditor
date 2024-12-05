package raf.draft.dsw.listener;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.sync.SyncEvent;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Point2D;

public class MouseRoomListener implements MouseListener, MouseMotionListener, MouseWheelListener {
    private RoomView roomView;

    public MouseRoomListener(RoomView roomView) {
        this.roomView = roomView;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if(roomView.getRoom().getHeight() == 0) {
            roomView.getTabbedPane().getProjectView().startEditRoomState();
        }else {
            roomView.getTabbedPane().getProjectView().startSelectionState();
        }
        //System.out.println(e.getPoint());
        roomView.getTabbedPane().getProjectView().getStateManager().getCurrentState().mouseClicked(
                e.getPoint(),roomView);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        //before we do anything we need to make sure that Room has dimension
        if(roomView.getRoom().getHeight() == 0) {
            roomView.getTabbedPane().getProjectView().startEditRoomState();

        }else {
            roomView.getTabbedPane().getProjectView().startSelectionState();
        }
        System.out.println("mousePressed");
        roomView.getTabbedPane().getProjectView().getStateManager().getCurrentState().mousePressed(
                e.getPoint(),roomView);
    }

    @Override
    public void mouseReleased(MouseEvent e) {

        roomView.getTabbedPane().getProjectView().getStateManager().getCurrentState().mouseReleased(
                e.getPoint(),roomView);
    }
    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {

        System.out.println("Mouse Wheel Moved ");
        double zoom = roomView.getZoom();
        double myXLocationNoZoom = e.getPoint().getX()*(1/ zoom);
        double myYLocationNoZoom = e.getPoint().getY()*(1/ zoom);
        Point2D newPosition= new Point2D.Double(myXLocationNoZoom, myYLocationNoZoom);

        roomView.getTabbedPane().getProjectView().getStateManager().getCurrentState().mouseWheelMoved(
                newPosition,roomView,e);
    }
    @Override
    public void mouseDragged(MouseEvent e) {
        if(roomView.getRoom().getHeight() == 0) {
            roomView.getTabbedPane().getProjectView().startEditRoomState();

        }
        double zoom = roomView.getZoom();
        double myXLocationNoZoom = e.getPoint().getX()*(1/ zoom);
        double myYLocationNoZoom = e.getPoint().getY()*(1/ zoom);
        Point2D newPosition= new Point2D.Double(myXLocationNoZoom, myYLocationNoZoom);

        roomView.getTabbedPane().getProjectView().getStateManager().getCurrentState().mouseDragged(
                newPosition,roomView);
    }


    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }


    @Override
    public void mouseMoved(MouseEvent e) {

    }


}
