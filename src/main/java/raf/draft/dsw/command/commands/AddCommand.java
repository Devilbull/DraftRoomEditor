package raf.draft.dsw.command.commands;

import raf.draft.dsw.command.AbstractCommand;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.*;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.items.*;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class AddCommand extends AbstractCommand {
    private RoomView roomView;
    private Point2D location;
    private String elementType;
    private Dimension elementDimensions;
    private List<RoomElementPainter> addedPainters = new ArrayList<>();

    public AddCommand(RoomView roomView, Point2D location, String elementType, Dimension elementDimensions) {
        this.roomView = roomView;
        this.location = location;
        this.elementType = elementType;
        this.elementDimensions = elementDimensions;
    }

    @Override
    public void doCommand() {
        if (!isValidElementType(elementType)) {
            JOptionPane.showMessageDialog(null, "Invalid element type", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        RoomElementPainter elementPainter = createElementPainter(elementType);
        if (elementPainter == null) return;

        if (isObjectOutOfBounds(elementPainter) || isObjectAlreadyExists(elementPainter)) return;

        roomView.addPainter(elementPainter);

        // Check if element exists in tree yet

        DraftTree tree = MainFrame.getInstance().getDraftTree();
        DraftTreeItem root = tree.getRoot();
        DraftTreeItem roomItem = tree.findDraftTreeItem(root, elementPainter.getRoomItem());

        if (roomItem == null) {
            addedPainters.add(elementPainter);
            addElementToTree(elementPainter);
        }
    }

    private boolean isValidElementType(String type) {
        return Objects.equals(type, "Bed") || Objects.equals(type, "Door") || Objects.equals(type, "Sink") ||
                Objects.equals(type, "Toilet") || Objects.equals(type, "Table") || Objects.equals(type, "Bathtub") ||
                Objects.equals(type, "Boiler") || Objects.equals(type, "Wardrobe") || Objects.equals(type, "WashingMachine");
    }

    private RoomElementPainter createElementPainter(String type) {
        int count = roomView.getNextElementCount(type);
        RoomElementPainter painter = null;

        switch (type) {
            case "Bed":
                Bed bed = new Bed("Bed " + count, roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                painter = new BedPainter((Bed) bed);
                break;
            case "Door":
                Door door = new Door("Door " + count, (DraftNode) roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                painter = new DoorPainter((Door) door);
                break;
            case "Sink":
                Sink sink = new Sink("Sink " + count, (DraftNode) roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                painter = new SinkPainter((Sink) sink);
                break;
            case "Toilet":
                Toilet toilet = new Toilet("Toilet " + count, (DraftNode) roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                painter = new ToiletPainter((Toilet) toilet);
                break;
            case "Table":
                Table table = new Table("Table " + count, (DraftNode) roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                painter = new TablePainter((Table) table);
                break;
            case "Bathtub":
                Bathtub bathtub = new Bathtub("Bathtub " + count, (DraftNode) roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                painter = new BathtubPainter((Bathtub) bathtub);
                break;
            case "Boiler":
                Boiler boiler = new Boiler("Boiler " + count, (DraftNode) roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                painter = new BoilerPainter((Boiler) boiler);
                break;
            case "Wardrobe":
                Wardrobe wardrobe = new Wardrobe("Wardrobe " + count, (DraftNode) roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                painter = new WardrobePainter((Wardrobe) wardrobe);
                break;
            case "WashingMachine":
                WashingMachine washingMachine = new WashingMachine("WashingMachine " + count, (DraftNode) roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                painter = new WashingMachinePainter((WashingMachine) washingMachine);
                break;
        }
        return painter;
    }

    private boolean isObjectOutOfBounds(RoomElementPainter painter) {
        if (!painter.ensureWithinBounds(location, painter.getRoomItem().getPixelDimensions(), roomView)) {
            JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
            return true;
        }
        return false;
    }

    private boolean isObjectAlreadyExists(RoomElementPainter painter) {
        for (RoomElementPainter rep : roomView.getPainters()) {
            if (rep.isThereAnotherObject(location, painter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "There already exists another object", "Error", JOptionPane.ERROR_MESSAGE);
                return true;
            }
        }
        return false;
    }

    private void addElementToTree(RoomElementPainter painter) {
        DraftTree draftTree = MainFrame.getInstance().getDraftTree();
        DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
        MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, painter.getRoomItem());
    }

    @Override
    public void undoCommand() {
        RoomElementPainter elementToBeDeleted = null;


        elementToBeDeleted = addedPainters.getLast();
        roomView.decreaseElementCount(elementToBeDeleted.getRoomItem().getName().split(" ")[0]);


        DraftTree draftTree = MainFrame.getInstance().getDraftTree();
        DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), elementToBeDeleted.getRoomItem());
        MainFrame.getInstance().getDraftTree().removeNode(roomDraftTree);

        addedPainters.remove(elementToBeDeleted);
    }
}
