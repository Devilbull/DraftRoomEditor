package raf.draft.dsw.command.commands;

import raf.draft.dsw.command.AbstractCommand;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.RoomElementPainter;
import raf.draft.dsw.model.sync.SyncEvent;

import java.awt.*;
import java.awt.geom.Dimension2D;
import java.awt.geom.Point2D;
import java.util.HashMap;
import java.util.Map;

public class ResizeCommand extends AbstractCommand {
    private final RoomView roomView;
    private final RoomElementPainter painter;
    private final Point2D initialPosition;
    private final Dimension initialDimensions;
    private final Point2D finalPosition;
    private final Dimension finalDimensions;

    public ResizeCommand(RoomView roomView, RoomElementPainter painter, Point2D initialPosition, Dimension initialDimensions, Point2D finalPosition, Dimension finalDimensions) {
        this.roomView = roomView;
        this.painter = painter;
        this.initialPosition = initialPosition;
        this.initialDimensions = initialDimensions;
        this.finalPosition = finalPosition;
        this.finalDimensions = finalDimensions;
    }

    @Override
    public void doCommand() {
        applyResize(finalPosition, finalDimensions);
    }

    @Override
    public void undoCommand() {
        applyResize(initialPosition, initialDimensions);
    }

    private void applyResize(Point2D position, Dimension dimensions) {
        painter.getRoomItem().setX((int) position.getX());
        painter.getRoomItem().setY((int) position.getY());
        painter.getRoomItem().setPixelDimension(dimensions);

        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD, roomView.getRoom());
        roomView.getRoom().notifySubscribers(syncEvent);
    }
}
