package raf.draft.dsw.state.states;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.state.State;

import java.awt.*;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;

public class EditRoomState implements State {
    @Override
    public void mouseClicked(Point2D position, RoomView roomView) {
        System.out.println("EditRoomState: mouseClicked");
        roomView.getRoom().showDimensionInputDialog();
        if(roomView.getRoom().getWidth() != 0) {
//            roomView.setPreferredSize(new Dimension(
//                    roomView.getRoom().getPixelDimensions().width,
//                    roomView.getRoom().getPixelDimensions().height
//            ));

            // Рассчитываем масштаб для отображения комнаты
            double scale = roomView.getScale();
            Dimension scaledDimensions = new Dimension(
                    (int) (roomView.getRoom().getPixelDimensions().width * scale),
                    (int) (roomView.getRoom().getPixelDimensions().height * scale)
            );

            // Устанавливаем размеры roomView с учётом масштаба
            roomView.setPreferredSize(scaledDimensions);

//            roomView.setPreferredSize(roomView.getRoom().getPixelDimensions());
            roomView.getTabbedPane().getProjectView().startSelectionState();
            roomView.getRoom().notifySubscribers(roomView.getRoom());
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
