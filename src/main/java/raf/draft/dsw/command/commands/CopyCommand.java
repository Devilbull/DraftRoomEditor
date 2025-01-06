package raf.draft.dsw.command.commands;

import raf.draft.dsw.command.AbstractCommand;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.RoomElementPainter;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.sync.SyncEvent;

import java.awt.geom.Point2D;

public class CopyCommand extends AbstractCommand {
    private RoomView roomView;
    private Point2D location;

    public CopyCommand(RoomView roomView, Point2D location) {
        this.roomView = roomView;
        this.location = location;
    }

    @Override
    public void doCommand() {
        for(RoomElementPainter rep : roomView.getPainters()){
            if(rep.elementAt(location,roomView) && !roomView.getClipboard().contains(rep.getRoomItem())){
                roomView.getClipboard().add(rep.getRoomItem());

            }
        }

        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD, (Room) roomView.getRoom());
        roomView.getRoom().notifySubscribers(syncEvent);

    }

    @Override
    public void undoCommand() {
            if(!roomView.getClipboard().isEmpty())
            roomView.getClipboard().removeLast();

    }
}
