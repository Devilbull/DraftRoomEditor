package raf.draft.dsw.command.commands;

import raf.draft.dsw.command.AbstractCommand;
import raf.draft.dsw.core.ElementChooser;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.*;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.items.*;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Point2D;
import java.util.Objects;

public class AddCommand extends AbstractCommand {
    private RoomView roomView;
    private Point2D location;
    private String str;
    private Dimension elementDimensions;

    public AddCommand(RoomView roomView, Point2D location, String str, Dimension elementDimensions) {
        this.roomView = roomView;
        this.location = location;
        this.str = str;
        this.elementDimensions = elementDimensions;
    }

    @Override
    public void doCommand() {


        if (Objects.equals(str, "Bed")) {
            int count = roomView.getNextElementCount("Bed");
            Bed bed = new Bed("Bed "+count, roomView.getRoom(),
                    (int) location.getX(), (int) location.getY(), elementDimensions, 0);


            BedPainter bp = new BedPainter(bed);

            // Checks if object is out of room borders
            if (!bp.ensureWithinBounds(location, bp.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(location, bp.getRoomItem().getPixelDimensions(), roomView)){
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
                    (int) location.getX(), (int) location.getY(),
                    elementDimensions, 0);
            DoorPainter doorPainter = new DoorPainter(door);

            // Checks if object is out of room borders
            if (!doorPainter.ensureWithinBounds(location, doorPainter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(location, doorPainter.getRoomItem().getPixelDimensions(), roomView)){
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
                    (int) location.getX(), (int) location.getY(),
                    elementDimensions, 0);
            SinkPainter sinkPainter = new SinkPainter(sink);

            // Checks if object is out of room borders
            if (!sinkPainter.ensureWithinBounds(location, sinkPainter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(location, sinkPainter.getRoomItem().getPixelDimensions(), roomView)){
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
                    (int) location.getX(), (int) location.getY(),
                    elementDimensions, 0);
            ToiletPainter toiletPainter = new ToiletPainter(toilet);

            // Checks if object is out of room borders
            if (!toiletPainter.ensureWithinBounds(location, toiletPainter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(location, toiletPainter.getRoomItem().getPixelDimensions(), roomView)){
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
                    (int) location.getX(), (int) location.getY(),
                    elementDimensions, 0);
            TablePainter tablePainter = new TablePainter(table);

            // Checks if object is out of room borders
            if (!tablePainter.ensureWithinBounds(location, tablePainter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(location, tablePainter.getRoomItem().getPixelDimensions(), roomView)){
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
                    (int) location.getX(), (int) location.getY(),
                    elementDimensions, 0);
            BathtubPainter bathtubPainter = new BathtubPainter(bathtub);

            // Checks if object is out of room borders
            if (!bathtubPainter.ensureWithinBounds(location, bathtubPainter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(location, bathtubPainter.getRoomItem().getPixelDimensions(), roomView)){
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
                    (int) location.getX(), (int) location.getY(),
                    elementDimensions, 0);
            BoilerPainter boilerPainter = new BoilerPainter(boiler);

            // Checks if object is out of room borders
            if (!boilerPainter.ensureWithinBounds(location, boilerPainter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(location, boilerPainter.getRoomItem().getPixelDimensions(), roomView)){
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
                    (int) location.getX(), (int) location.getY(),
                    elementDimensions, 0);
            WardrobePainter wardrobePainter = new WardrobePainter(wardrobe);

            // Checks if object is out of room borders
            if (!wardrobePainter.ensureWithinBounds(location, wardrobePainter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(location, wardrobePainter.getRoomItem().getPixelDimensions(), roomView)){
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
                    (int) location.getX(), (int) location.getY(),
                    elementDimensions, 0);
            WashingMachinePainter washingMachinePainter = new WashingMachinePainter(washingMachine);

            // Checks if object is out of room borders
            if (!washingMachinePainter.ensureWithinBounds(location, washingMachinePainter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(location, washingMachinePainter.getRoomItem().getPixelDimensions(), roomView)){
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
    public void undoCommand() {
        RoomElementPainter elementToBeDeleted = null;

        for(RoomElementPainter rep : roomView.getPainters()){
            if(rep.elementAt(location, roomView)){
                elementToBeDeleted = rep;
                roomView.decreaseElementCount(rep.getRoomItem().getName().split(" ")[0]);
                break;
            }
        }

        if (elementToBeDeleted != null) {
            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), elementToBeDeleted.getRoomItem());
            MainFrame.getInstance().getDraftTree().removeNode(roomDraftTree);
        }
    }
}
