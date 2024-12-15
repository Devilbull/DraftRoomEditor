package raf.draft.dsw.state.states;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.RoomElementPainter;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.sync.SyncEvent;
import raf.draft.dsw.state.State;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;

public class RotateState implements State {
    @Override
    public void mouseClicked(Point2D position, RoomView roomView) {
        boolean rightyTightyLeftyLoosey = askForRotation();
        int direction = rightyTightyLeftyLoosey ? 1 : -1;

        for(RoomElementPainter rep : roomView.getPainters()){
            if(rep.elementAt(position, roomView)){
                int currentRotation = rep.getRoomItem().getRotation();
                int newRotation = (currentRotation + direction + 4) % 4;
                rep.getRoomItem().setRotation(newRotation);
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

    public static Boolean askForRotation() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 10));

        JButton rotateLeftButton = new JButton("Rotate Left");
        JButton rotateRightButton = new JButton("Rotate Right");

        final Boolean[] rotationResult = {null};


        rotateLeftButton.addActionListener(e -> {
            rotationResult[0] = false;
            SwingUtilities.getWindowAncestor(panel).dispose();
        });

        rotateRightButton.addActionListener(e -> {
            rotationResult[0] = true;
            SwingUtilities.getWindowAncestor(panel).dispose();
        });

        panel.add(rotateLeftButton);
        panel.add(rotateRightButton);


        JOptionPane pane = new JOptionPane(panel, JOptionPane.PLAIN_MESSAGE, JOptionPane.DEFAULT_OPTION, null, new Object[]{}, null);
        JDialog dialog = pane.createDialog("Choose Rotation Direction");
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setVisible(true);


        if (rotationResult[0] == null) {
            return false;
        }

        return rotationResult[0];
    }
}
