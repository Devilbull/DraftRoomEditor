package raf.draft.dsw.command.commands;

import raf.draft.dsw.command.AbstractCommand;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.RoomElementPainter;

import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

public class DeleteCommand extends AbstractCommand {
    private RoomView roomView;
    private Point2D location;
    private List<RoomElementPainter> deletedPainter = new ArrayList<>();

    public DeleteCommand(RoomView roomView, Point2D location) {
        this.roomView = roomView;
        this.location = location;
    }

    @Override
    public void doCommand() {
        RoomElementPainter elementToBeDeleted = null;

        for(RoomElementPainter rep : roomView.getPainters()){
            if(rep.elementAt(location, roomView)){
                elementToBeDeleted = rep;
                break;
            }
        }

        if (elementToBeDeleted != null) {
            deletedPainter.add(elementToBeDeleted);
            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), elementToBeDeleted.getRoomItem());
            MainFrame.getInstance().getDraftTree().removeNode(roomDraftTree);
        }
    }

    @Override
    public void undoCommand() {
        RoomElementPainter elementToAdd = deletedPainter.getLast();

        roomView.addPainter(elementToAdd);
        DraftTree draftTree = MainFrame.getInstance().getDraftTree();

        DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());

        MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, elementToAdd.getRoomItem());
        deletedPainter.remove(elementToAdd);
    }
}
