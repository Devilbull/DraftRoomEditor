package raf.draft.dsw.command.commands;

import raf.draft.dsw.command.AbstractCommand;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.*;
import raf.draft.dsw.model.structures.items.*;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.model.sync.SyncEvent;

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
    private RoomItem roomItem;

    public AddCommand(RoomView roomView, Point2D location, String elementType, Dimension elementDimensions, RoomItem roomItem) {
        this.roomView = roomView;
        this.location = location;
        this.elementType = elementType;
        this.elementDimensions = elementDimensions;
        this.roomItem = roomItem;
    }

    @Override
    public void doCommand() {
        if (!isValidElementType(elementType)) {
            showError("Invalid element type");
            return;
        }

        if (addedPainters.isEmpty()) {
            RoomElementPainter elementPainter = createElementPainterBasedOnRoomItem();

            if (elementPainter == null || isInvalidElementPainter(elementPainter)) {
                return;
            }

            processNewElementPainter(elementPainter);
        } else {
            processExistingPainter();
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(null, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private RoomElementPainter createElementPainterBasedOnRoomItem() {
        return createElementPainter(elementType, roomItem != null);
    }

    private boolean isInvalidElementPainter(RoomElementPainter elementPainter) {
        return isObjectOutOfBounds(elementPainter) || isObjectAlreadyExists(elementPainter);
    }

    private void processNewElementPainter(RoomElementPainter elementPainter) {
        roomView.addPainter(elementPainter);
        notifyRoomSubscribers();

        if (roomItem == null) {
            addedPainters.add(elementPainter);
            addElementToTree(elementPainter);
        }
    }

    private void processExistingPainter() {
        RoomElementPainter lastPainter = addedPainters.getLast();
        roomView.addPainter(lastPainter);
        addElementToTree(lastPainter);
        notifyRoomSubscribers();
    }

    private void notifyRoomSubscribers() {
        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD);
        roomView.getRoom().notifySubscribers(syncEvent);
    }

    private boolean isValidElementType(String type) {
        return Objects.equals(type, "Bed") || Objects.equals(type, "Door") || Objects.equals(type, "Sink") ||
                Objects.equals(type, "Toilet") || Objects.equals(type, "Table") || Objects.equals(type, "Bathtub") ||
                Objects.equals(type, "Boiler") || Objects.equals(type, "Wardrobe") || Objects.equals(type, "WashingMachine");
    }

    private RoomElementPainter createElementPainter(String type, boolean is_object_already_exists) {
        int count = roomView.getNextElementCount(type);
        RoomElementPainter painter = null;

        switch (type) {
            case "Bed":
                Bed bed;
                if (is_object_already_exists) {
                    bed = (Bed) roomItem;
                } else {
                    bed = new Bed("Bed " + count, roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                }
                painter = new BedPainter(bed);
                break;
            case "Door":
                Door door;
                if (is_object_already_exists) {
                    door = (Door) roomItem;
                } else {
                    door = new Door("Door " + count, roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                }
                painter = new DoorPainter(door);
                break;
            case "Sink":
                Sink sink;
                if (is_object_already_exists) {
                    sink = (Sink) roomItem;
                } else {
                    sink = new Sink("Sink " + count, roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                }
                painter = new SinkPainter(sink);
                break;
            case "Toilet":
                Toilet toilet;
                if (is_object_already_exists) {
                    toilet = (Toilet) roomItem;
                } else {
                    toilet = new Toilet("Toilet " + count, roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                }
                painter = new ToiletPainter(toilet);
                break;
            case "Table":
                Table table;
                if (is_object_already_exists) {
                    table = (Table) roomItem;
                } else {
                    table = new Table("Table " + count, roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                }
                painter = new TablePainter(table);
                break;
            case "Bathtub":
                Bathtub bathtub;
                if (is_object_already_exists) {
                    bathtub = (Bathtub) roomItem;
                } else {
                    bathtub = new Bathtub("Bathtub " + count, roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                }
                painter = new BathtubPainter(bathtub);
                break;
            case "Boiler":
                Boiler boiler;
                if (is_object_already_exists) {
                    boiler = (Boiler) roomItem;
                } else {
                    boiler = new Boiler("Boiler " + count, roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                }
                painter = new BoilerPainter(boiler);
                break;
            case "Wardrobe":
                Wardrobe wardrobe;
                if (is_object_already_exists) {
                    wardrobe = (Wardrobe) roomItem;
                } else {
                    wardrobe = new Wardrobe("Wardrobe " + count, roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                }
                painter = new WardrobePainter(wardrobe);
                break;
            case "WashingMachine":
                WashingMachine washingMachine;
                if (is_object_already_exists) {
                    washingMachine = (WashingMachine) roomItem;
                } else {
                    washingMachine = new WashingMachine("WashingMachine " + count, roomView.getRoom(), (int) location.getX(), (int) location.getY(), elementDimensions, 0);
                }
                painter = new WashingMachinePainter(washingMachine);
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


    }
}
