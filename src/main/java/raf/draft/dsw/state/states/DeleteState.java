package raf.draft.dsw.state.states;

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

        RoomElementPainter elementToBeDeleted = null;

        for(RoomElementPainter rep : roomView.getPainters()){
            if(rep.elementAt(position, roomView)){
                elementToBeDeleted = rep;
                break;
            }
        }

        if (elementToBeDeleted != null) {
            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), elementToBeDeleted.getRoomItem());
            MainFrame.getInstance().getDraftTree().removeNode(roomDraftTree);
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
