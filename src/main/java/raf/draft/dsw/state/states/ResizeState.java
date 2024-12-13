package raf.draft.dsw.state.states;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.ResizePainter;
import raf.draft.dsw.gui.swing.view.painters.RoomElementPainter;
import raf.draft.dsw.gui.swing.view.painters.SelectionPainter;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.items.RoomItem;
import raf.draft.dsw.model.sync.SyncEvent;
import raf.draft.dsw.state.State;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class ResizeState implements State {

    private RoomElementPainter selectedElement;
    private Rectangle2D[] points;
    private Point2D[] lastPoints = new Point2D[3];
    private int pos = -1;

    @Override
    public void mouseClicked(Point2D position, RoomView roomView) {
        if (!selectedElement.elementAt(position, roomView)) {
            selectedElement.getRoomItem().setColor(Color.BLACK);
            roomView.getPainters().removeIf(rep -> rep instanceof ResizePainter);
            roomView.repaint();
        }

    }

    @Override
    public void mousePressed(Point2D position, RoomView roomView) {

        if (!roomView.getSelectedElements().isEmpty()) {

            System.out.println("ResizeState: Inside mousePressed");
            RoomElementPainter rep = roomView.getSelectedElements().getFirst();

            ResizePainter resizePainter = new ResizePainter(rep, roomView.getScale());
            roomView.addPainter(resizePainter);

            this.selectedElement = rep;
            this.points = resizePainter.points;

            roomView.getSelectedElements().clear();
            roomView.removeAllSelectionPainters();
        }


        if (points != null) {
            for (int i = 0; i < points.length; i++) {
                if (points[i].contains(position)) {
                    pos = i;
                    // initialize preDrag points
                    for(int j = 0; j < 3; j++){
                        lastPoints[j] = new Point2D.Double(points[j].getX(), points[j].getY());
                    }
                    return;
                }
            }
        }

    }

    @Override
    public void mouseDragged(Point2D secondPosition, RoomView roomView) {

        if (pos == -1)
            return;
        if(pos != 2){ //if 2, it's a shape drag
            points[pos].setRect(secondPosition.getX(),secondPosition.getY(),points[pos].getWidth(),
                    points[pos].getHeight());
            int otherEnd = (pos==1)?2:1; //Get the end other than what is being dragged (top-left or bottom-right)
            //Get the x,y of the centre of the line joining the 2 new diagonal vertices, which will be new points[2]
            double newPoint2X = points[otherEnd].getX() + (points[pos].getX() - points[otherEnd].getX())/2;
            double newPoint2Y = points[otherEnd].getY() + (points[pos].getY() - points[otherEnd].getY())/2;
            points[2].setRect(newPoint2X, newPoint2Y, points[2].getWidth(), points[2].getHeight());
        }
        else{ //Shape drag, 1,2,3 points/marker rects need to move equal amounts
            double deltaX = secondPosition.getX() - lastPoints[2].getX();
            double deltaY = secondPosition.getY() - lastPoints[2].getY();
            for(int j = 0; j < 3; j++)
                points[j].setRect((lastPoints[j].getX() + deltaX),(lastPoints[j].getY() + deltaY),points[j].getWidth(),
                        points[j].getHeight());

        }

        double scale = roomView.getScale();

        int x = (int) points[0].getCenterX();
        int y = (int) points[0].getCenterY();
        int width = (int)(Math.abs(points[1].getCenterX()-points[0].getCenterX()) / scale);
        int height = (int)(Math.abs(points[1].getCenterY()- points[0].getCenterY()) / scale);

        // Checks if object is out of room borders
        if (!selectedElement.ensureWithinBounds(new Point2D.Double(points[0].getCenterX(), points[0].getCenterY()), selectedElement, roomView)) {
            JOptionPane.showMessageDialog(null, "You cannot resize object out of room", "Error", JOptionPane.ERROR_MESSAGE);

//            int last_x = (int) points[2].getCenterX();
//            int last_y = (int) points[2].getCenterY();
//            selectedElement.getRoomItem().setX(last_x);
//            selectedElement.getRoomItem().setY(last_y);
//
//            roomView.getRoom().notifySubscribers(roomView.getRoom());

            return;
        }

        // If another object exist at the same position
        for (RoomElementPainter rep : roomView.getPainters()) {
            if (!(rep instanceof ResizePainter) && !(rep.equals(selectedElement))) {
                if (rep.isThereAnotherObject(new Point2D.Double(points[0].getCenterX(), points[0].getCenterY()), selectedElement, roomView)) {
                    JOptionPane.showMessageDialog(null, "There already exists another object", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

        }

        selectedElement.getRoomItem().setX(x);
        selectedElement.getRoomItem().setY(y);
        selectedElement.getRoomItem().setPixelDimension(new Dimension(width, height));

        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD, (Room) roomView.getRoom());
        roomView.getRoom().notifySubscribers(syncEvent);


    }

    @Override
    public void mouseReleased(Point2D endingPosition, RoomView roomView) {
        pos = -1;
    }

    @Override
    public void mouseWheelMoved(Point2D position, RoomView roomView, MouseWheelEvent e) {

    }
}
