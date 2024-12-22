package raf.draft.dsw.command.commands;

import raf.draft.dsw.command.AbstractCommand;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.RoomElementPainter;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.sync.SyncEvent;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Point2D;

public class RotateCommand extends AbstractCommand {
    private RoomView roomView;
    private Point2D position;
    private boolean rightyTightyLeftyLoosey;

    public RotateCommand(RoomView roomView, Point2D position, boolean rightyTightyLeftyLoosey) {
        this.roomView = roomView;
        this.position = position;
        this.rightyTightyLeftyLoosey = rightyTightyLeftyLoosey;
    }

    @Override
    public void doCommand() {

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
    public void undoCommand() {
        int direction = rightyTightyLeftyLoosey ? -1 : 1;

        for (RoomElementPainter rep : roomView.getPainters()) {
            if (rep.elementAt(position, roomView)) {
                int currentRotation = rep.getRoomItem().getRotation();
                int newRotation = (currentRotation + direction + 4) % 4;
                rep.getRoomItem().setRotation(newRotation);
            }
        }


        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD, (Room) roomView.getRoom());
        roomView.getRoom().notifySubscribers(syncEvent);

    }


}
