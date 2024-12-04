package raf.draft.dsw.state.states;

import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.BedPainter;
import raf.draft.dsw.model.structures.items.Bed;
import raf.draft.dsw.state.State;

import java.awt.*;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;

public class AddState implements State {
    @Override
    public void mouseClicked(Point2D position, RoomView roomView) {
        /*
        Bed bed = new Bed()

        BedPainter bp = new (bed);
        roomview.getPainterList().add(bp)

        dodavanje u model (addChild())
        dodavanje u tree
         */

        System.out.println(roomView.getRoom().getName());

        Bed bed = new Bed("bed1", roomView.getRoom(), (int) position.getX(), (int) position.getY(), new Dimension(9, 20), 0);
        BedPainter bp = new BedPainter(bed);

        roomView.addPainter(bp);

        DraftTree draftTree = MainFrame.getInstance().getDraftTree();

        DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());

        MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, bed);

        System.out.println("mouseClicked working");
    }

    @Override
    public void mousePressed(Point2D position, RoomView roomView) {
//        System.out.println("mousePressed working");
    }

    @Override
    public void mouseDragged(Point2D startingPosition, RoomView roomView) {
//        System.out.println("mouseDragged working");
    }

    @Override
    public void mouseReleased(Point2D endingPosition, RoomView roomView) {
//        System.out.println("mouseReleased working");
    }

    @Override
    public void mouseWheelMoved(Point2D position, RoomView roomView, MouseWheelEvent e) {
//        System.out.println("mouseWheelMoved working");
    }
}
