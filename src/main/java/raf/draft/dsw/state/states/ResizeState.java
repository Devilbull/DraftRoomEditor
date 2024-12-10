package raf.draft.dsw.state.states;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.RoomElementPainter;
import raf.draft.dsw.state.State;

import java.awt.*;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;

public class ResizeState implements State {

    private Point2D startingPoint = null;
//    private Point2D endingPoint = null;
    private RoomElementPainter selectedElement = null;
    @Override
    public void mouseClicked(Point2D position, RoomView roomView) {

    }

    @Override
    public void mousePressed(Point2D position, RoomView roomView) {

        System.out.println("ResizeState: mousePressed");

        for (RoomElementPainter rep : roomView.getPainters()) {
//            Point2D bottomRightCorner = new Point2D.Double(
//                    rep.getRoomItem().getX() + rep.getRoomItem().getPixelDimensions().getWidth(),
//                    rep.getRoomItem().getY() + rep.getRoomItem().getPixelDimensions().getHeight()
//            );

//            if (position.distance(bottomRightCorner) <= 5) {
            if (rep.elementAt(position, roomView)) {
                selectedElement = rep;
                startingPoint = position;

                System.out.println("ResizeState: mousePressed: tapped at right down corner");

                break;
            }
        }
    }

    @Override
    public void mouseDragged(Point2D startingPosition, RoomView roomView) {

        System.out.println("ResizeState: mouseDragged");

        if (selectedElement == null || startingPoint == null) {
            return;
        }

        System.out.println("StartingPosition: " + startingPosition);
        System.out.println("startingPoint: " + startingPoint);
        double deltaX = startingPosition.getX() - startingPoint.getX();
        double deltaY = startingPosition.getY() - startingPoint.getY();

        Dimension newDimensions = new Dimension(
                (int) Math.max(10,selectedElement.getRoomItem().getPixelDimensions().getWidth() + deltaX),
                (int) Math.max(10,selectedElement.getRoomItem().getPixelDimensions().getHeight() + deltaY)
        );
        System.out.println("PixelDimenstion before: " + selectedElement.getRoomItem().getPixelDimensions());
        selectedElement.getRoomItem().setPixelDimenstion(newDimensions);
        System.out.println("PixelDimenstion after: " + selectedElement.getRoomItem().getPixelDimensions());

//        startingPoint = startingPosition;

        roomView.getRoom().notifySubscribers(roomView.getRoom());
    }

    @Override
    public void mouseReleased(Point2D endingPosition, RoomView roomView) {
        System.out.println("ResizeState: mouseReleased");

        selectedElement = null;
        startingPoint = null;
    }

    @Override
    public void mouseWheelMoved(Point2D position, RoomView roomView, MouseWheelEvent e) {

    }
}
