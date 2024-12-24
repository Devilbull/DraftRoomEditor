package raf.draft.dsw.state.states;

import raf.draft.dsw.command.commands.DeleteCommand;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.RoomElementPainter;
import raf.draft.dsw.state.State;

import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;

public class DeleteState implements State {
    @Override
    public void mouseClicked(Point2D position, RoomView roomView) {
        DeleteCommand deleteCommand = new DeleteCommand(roomView,position);
        ApplicationFramework.getInstance().getCommandManager().addCommand(deleteCommand);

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
