package raf.draft.dsw.command.commands;

import raf.draft.dsw.command.AbstractCommand;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.*;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.items.*;
import raf.draft.dsw.model.sync.SyncEvent;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PasteCommand extends AbstractCommand {
    private RoomView roomView;
    private int baseOffset = 10;
    private Map<Prototype, Integer> elementOffsets = new HashMap<>();
    private ArrayList<Prototype> addedPainters = new ArrayList<>();
    public PasteCommand(RoomView roomView) {
        this.roomView = roomView;
    }

    @Override
    public void doCommand() {
        List<Prototype> newItems = new ArrayList<>();
        for(Prototype proto : roomView.getClipboard()){
            int currentOffset = elementOffsets.getOrDefault(proto, baseOffset);

            Prototype pastedItem = proto.clone();



            if (pastedItem instanceof Bed) {
                Bed bed = (Bed) pastedItem;
                bed.setX(bed.getX() + currentOffset);
                bed.setY(bed.getY() + currentOffset);
                newItems.add(bed);
            } else if(pastedItem instanceof Bathtub){
                Bathtub bathtub = (Bathtub) pastedItem;
                bathtub.setX(bathtub.getX() + currentOffset);
                bathtub.setY(bathtub.getY() + currentOffset);
                newItems.add(bathtub);
            }else if(pastedItem instanceof Toilet){
                Toilet toilet = (Toilet) pastedItem;
                toilet.setX(toilet.getX() + currentOffset);
                toilet.setY(toilet.getY() + currentOffset);
                newItems.add(toilet);
            }else if(pastedItem instanceof Wardrobe){
                Wardrobe wardrobe = (Wardrobe) pastedItem;
                wardrobe.setX(wardrobe.getX() + currentOffset);
                wardrobe.setY(wardrobe.getY() + currentOffset);
                newItems.add(wardrobe);
            }else if(pastedItem instanceof WashingMachine){
                WashingMachine washingMachine = (WashingMachine) pastedItem;
                washingMachine.setX(washingMachine.getX() + currentOffset);
                washingMachine.setY(washingMachine.getY() + currentOffset);
                newItems.add(washingMachine);
            }else if(pastedItem instanceof Sink){
                Sink sink = (Sink) pastedItem;
                sink.setX(sink.getX() + currentOffset);
                sink.setY(sink.getY() + currentOffset);
                newItems.add(sink);
            }else if(pastedItem instanceof Boiler){
                Boiler boiler = (Boiler) pastedItem;
                boiler.setX(boiler.getX() + currentOffset);
                boiler.setY(boiler.getY() + currentOffset);
                newItems.add(boiler);
            }else if(pastedItem instanceof Table){
                Table table = (Table) pastedItem;
                table.setX(table.getX() + currentOffset);
                table.setY(table.getY() + currentOffset);
                newItems.add(table);
            }else {
                Door door = (Door) pastedItem;
                door.setX(door.getX() + currentOffset);
                door.setY(door.getY() + currentOffset);
                newItems.add(door);
            }
            elementOffsets.put(proto, currentOffset + baseOffset);

        }

        for (Prototype proto : newItems) {
            RoomElementPainter painter = createPainterForPrototype(proto);
            if (painter == null) continue;

            if (!painter.ensureWithinBounds(new Point(painter.getRoomItem().getX(), painter.getRoomItem().getY()),
                    painter.getRoomItem().getPixelDimensions(), roomView)) {
                JOptionPane.showMessageDialog(null, "Your pasted object is out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            roomView.addPainter(painter);
            addedPainters.add(proto);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, (RoomItem) proto);
        }

        roomView.getClipboard().clear();
        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD, (Room) roomView.getRoom());
        roomView.getRoom().notifySubscribers(syncEvent);
    }

    @Override
    public void undoCommand() {
        RoomElementPainter elementToBeDeleted = null;

       for(Prototype proto : addedPainters){
           int currentOffset = elementOffsets.getOrDefault(proto, baseOffset);
           elementOffsets.put(proto, currentOffset - baseOffset);
           elementToBeDeleted = createPainterForPrototype(proto);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
           assert elementToBeDeleted != null;
           DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), elementToBeDeleted.getRoomItem());
            MainFrame.getInstance().getDraftTree().removeNode(roomDraftTree);

        }
        roomView.getClipboard().addAll(addedPainters);
        addedPainters.clear();

    }

    private RoomElementPainter createPainterForPrototype(Prototype proto) {
        if (proto instanceof Bed) {
            return new BedPainter((Bed) proto);
        } else if (proto instanceof Bathtub) {
            return new BathtubPainter((Bathtub) proto);
        } else if (proto instanceof Toilet) {
            return new ToiletPainter((Toilet) proto);
        } else if (proto instanceof Wardrobe) {
            return new WardrobePainter((Wardrobe) proto);
        } else if (proto instanceof WashingMachine) {
            return new WashingMachinePainter((WashingMachine) proto);
        } else if (proto instanceof Sink) {
            return new SinkPainter((Sink) proto);
        } else if (proto instanceof Boiler) {
            return new BoilerPainter((Boiler) proto);
        } else if (proto instanceof Table) {
            return new TablePainter((Table) proto);
        } else if (proto instanceof Door) {
            return new DoorPainter((Door) proto);
        }
        return null;
    }
}
