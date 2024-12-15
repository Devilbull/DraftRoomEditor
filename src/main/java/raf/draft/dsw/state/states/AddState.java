package raf.draft.dsw.state.states;

import raf.draft.dsw.core.ElementChooser;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.*;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.items.*;
import raf.draft.dsw.state.State;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;
import java.util.Objects;

public class AddState implements State {
    @Override
    public void mouseClicked(Point2D localPosition, RoomView roomView) {


        // If user clicked at another object
        for(RoomElementPainter rep : roomView.getPainters()){
            if(rep.elementAt(localPosition, roomView)){
                return;
            }
        }

        String str = ElementChooser.showElementChooser();

        // Pitamo korisnika za dimenzije objekta (npr. Door, Bed, Sink, itd.)
        Dimension elementDimensions = ElementChooser.askForDimensions();
        if (elementDimensions == null) {
            return;
        }

        if (Objects.equals(str, "Bed")) {
            int count = roomView.getNextElementCount("Bed");
            Bed bed = new Bed("Bed "+count, roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(), elementDimensions, 0);


            BedPainter bp = new BedPainter(bed);

            // Checks if object is out of room borders
            if (!bp.ensureWithinBounds(localPosition, bp.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(localPosition, bp.getRoomItem().getPixelDimensions(), roomView)){
                    JOptionPane.showMessageDialog(null, "There already exists another object", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }


            roomView.addPainter(bp);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();

            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());

            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, bed);

        } else if (Objects.equals(str, "Door")) {
            int count = roomView.getNextElementCount("Door");
            Door door = new Door("Door "+count, (DraftNode) roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(),
                    elementDimensions, 0);
            DoorPainter doorPainter = new DoorPainter(door);

            // Checks if object is out of room borders
            if (!doorPainter.ensureWithinBounds(localPosition, doorPainter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(localPosition, doorPainter.getRoomItem().getPixelDimensions(), roomView)){
                    JOptionPane.showMessageDialog(null, "There already exists another object", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            roomView.addPainter(doorPainter);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, door);
        } else if (Objects.equals(str, "Sink")) {
            int count = roomView.getNextElementCount("Sink");
            Sink sink = new Sink("Sink "+count, (DraftNode) roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(),
                    elementDimensions, 0);
            SinkPainter sinkPainter = new SinkPainter(sink);

            // Checks if object is out of room borders
            if (!sinkPainter.ensureWithinBounds(localPosition, sinkPainter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(localPosition, sinkPainter.getRoomItem().getPixelDimensions(), roomView)){
                    JOptionPane.showMessageDialog(null, "There already exists another object", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            roomView.addPainter(sinkPainter);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, sink);
        } else if (Objects.equals(str, "Toilet")) {
            int count = roomView.getNextElementCount("Toilet");
            Toilet toilet = new Toilet("Toilet "+count, (DraftNode) roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(),
                    elementDimensions, 0);
            ToiletPainter toiletPainter = new ToiletPainter(toilet);

            // Checks if object is out of room borders
            if (!toiletPainter.ensureWithinBounds(localPosition, toiletPainter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(localPosition, toiletPainter.getRoomItem().getPixelDimensions(), roomView)){
                    JOptionPane.showMessageDialog(null, "There already exists another object", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            roomView.addPainter(toiletPainter);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, toilet);
        } else if (Objects.equals(str, "Table")) {
            int count = roomView.getNextElementCount("Table");
            Table table = new Table("Table "+count, (DraftNode) roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(),
                    elementDimensions, 0);
            TablePainter tablePainter = new TablePainter(table);

            // Checks if object is out of room borders
            if (!tablePainter.ensureWithinBounds(localPosition, tablePainter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(localPosition, tablePainter.getRoomItem().getPixelDimensions(), roomView)){
                    JOptionPane.showMessageDialog(null, "There already exists another object", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            roomView.addPainter(tablePainter);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, table);
        } else if (Objects.equals(str, "Bathtub")) {
            int count = roomView.getNextElementCount("Bathtub");
            Bathtub bathtub = new Bathtub("Bathtub " +count, (DraftNode) roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(),
                    elementDimensions, 0);
            BathtubPainter bathtubPainter = new BathtubPainter(bathtub);

            // Checks if object is out of room borders
            if (!bathtubPainter.ensureWithinBounds(localPosition, bathtubPainter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(localPosition, bathtubPainter.getRoomItem().getPixelDimensions(), roomView)){
                    JOptionPane.showMessageDialog(null, "There already exists another object", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            roomView.addPainter(bathtubPainter);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, bathtub);
        } else if (Objects.equals(str, "Boiler")) {
            int count = roomView.getNextElementCount("Boiler");
            Boiler boiler = new Boiler("Boiler "+count, (DraftNode) roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(),
                    elementDimensions, 0);
            BoilerPainter boilerPainter = new BoilerPainter(boiler);

            // Checks if object is out of room borders
            if (!boilerPainter.ensureWithinBounds(localPosition, boilerPainter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(localPosition, boilerPainter.getRoomItem().getPixelDimensions(), roomView)){
                    JOptionPane.showMessageDialog(null, "There already exists another object", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            roomView.addPainter(boilerPainter);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, boiler);
        } else if (Objects.equals(str, "Wardrobe")) {
            int count = roomView.getNextElementCount("Wardrobe");
            Wardrobe wardrobe = new Wardrobe("Wardrobe "+count, (DraftNode) roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(),
                    elementDimensions, 0);
            WardrobePainter wardrobePainter = new WardrobePainter(wardrobe);

            // Checks if object is out of room borders
            if (!wardrobePainter.ensureWithinBounds(localPosition, wardrobePainter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(localPosition, wardrobePainter.getRoomItem().getPixelDimensions(), roomView)){
                    JOptionPane.showMessageDialog(null, "There already exists another object", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            roomView.addPainter(wardrobePainter);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, wardrobe);
        } else if (Objects.equals(str, "WashingMachine")) {
            int count = roomView.getNextElementCount("WashingMachine");
            WashingMachine washingMachine = new WashingMachine("WashingMachine "+count, (DraftNode) roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(),
                    elementDimensions, 0);
            WashingMachinePainter washingMachinePainter = new WashingMachinePainter(washingMachine);

            // Checks if object is out of room borders
            if (!washingMachinePainter.ensureWithinBounds(localPosition, washingMachinePainter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(localPosition, washingMachinePainter.getRoomItem().getPixelDimensions(), roomView)){
                    JOptionPane.showMessageDialog(null, "There already exists another object", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            roomView.addPainter(washingMachinePainter);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, washingMachine);
        }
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
