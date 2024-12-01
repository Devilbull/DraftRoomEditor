package raf.draft.dsw.listener;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;

import java.awt.event.*;

public class MouseRoomListener implements MouseListener, MouseMotionListener, MouseWheelListener {
    private RoomView roomView;

    public MouseRoomListener(RoomView roomView) {
        this.roomView = roomView;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        //before we do anything we need to make sure that Room has dimension
        if(roomView.getRoom().getHeight() == 0) {
            roomView.getRoom().showDimensionInputDialog();
            return;
        }
        System.out.println(e.getPoint());
        roomView.getTabbedPane().getProjectView().getStateManager().getCurrentState().mouseClicked(
                e.getPoint(),roomView);
    }

    @Override
    public void mousePressed(MouseEvent e) {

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
        roomView.getTabbedPane().getProjectView().getStateManager().getCurrentState().mouseWheelMoved(
                e.getPoint(),roomView,e);
    }
    @Override
    public void mouseDragged(MouseEvent e) {
        roomView.getTabbedPane().getProjectView().getStateManager().getCurrentState().mouseDragged(
                e.getPoint(),roomView);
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
