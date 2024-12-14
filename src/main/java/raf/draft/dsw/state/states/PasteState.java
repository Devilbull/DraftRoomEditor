package raf.draft.dsw.state.states;

import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.*;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.items.*;
import raf.draft.dsw.model.sync.SyncEvent;
import raf.draft.dsw.state.State;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PasteState implements State {
    private int baseOffset = 10;
    private Map<Prototype, Integer> elementOffsets = new HashMap<>();
    @Override
    public void mouseClicked(Point2D position, RoomView roomView) {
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

        for(Prototype proto : newItems){
            if(proto instanceof Bed){
                BedPainter bp = new BedPainter((Bed) proto);

                if (!bp.ensureWithinBounds(new Point(bp.getRoomItem().getX(),bp.getRoomItem().getY()), bp.getRoomItem().getPixelDimensions(), roomView)) {
                    JOptionPane.showMessageDialog(null, "Your pasted object is out of room", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                roomView.addPainter(bp);

                DraftTree draftTree = MainFrame.getInstance().getDraftTree();

                DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());

                MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, (RoomItem) proto);
            }else if(proto instanceof Bathtub){
                BathtubPainter bp = new BathtubPainter((Bathtub) proto);
                if (!bp.ensureWithinBounds(new Point(bp.getRoomItem().getX(),bp.getRoomItem().getY()), bp.getRoomItem().getPixelDimensions(), roomView)) {
                    JOptionPane.showMessageDialog(null, "Your pasted object is out of room", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                roomView.addPainter(bp);

                DraftTree draftTree = MainFrame.getInstance().getDraftTree();

                DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());

                MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, (RoomItem) proto);
            }else if(proto instanceof Toilet){
                ToiletPainter bp = new ToiletPainter((Toilet) proto);
                if (!bp.ensureWithinBounds(new Point(bp.getRoomItem().getX(),bp.getRoomItem().getY()), bp.getRoomItem().getPixelDimensions(), roomView)) {
                    JOptionPane.showMessageDialog(null, "Your pasted object is out of room", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                roomView.addPainter(bp);

                DraftTree draftTree = MainFrame.getInstance().getDraftTree();

                DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());

                MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, (RoomItem) proto);
            }else if(proto instanceof Wardrobe){
                WardrobePainter bp = new WardrobePainter((Wardrobe) proto);
                if (!bp.ensureWithinBounds(new Point(bp.getRoomItem().getX(),bp.getRoomItem().getY()), bp.getRoomItem().getPixelDimensions(), roomView)) {
                    JOptionPane.showMessageDialog(null, "Your pasted object is out of room", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                roomView.addPainter(bp);

                DraftTree draftTree = MainFrame.getInstance().getDraftTree();

                DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());

                MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, (RoomItem) proto);
            }else if(proto instanceof WashingMachine){
                WashingMachinePainter bp = new WashingMachinePainter((WashingMachine) proto);
                if (!bp.ensureWithinBounds(new Point(bp.getRoomItem().getX(),bp.getRoomItem().getY()), bp.getRoomItem().getPixelDimensions(), roomView)) {
                    JOptionPane.showMessageDialog(null, "Your pasted object is out of room", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                roomView.addPainter(bp);

                DraftTree draftTree = MainFrame.getInstance().getDraftTree();

                DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());

                MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, (RoomItem) proto);
            }else if(proto instanceof Sink){
                SinkPainter bp = new SinkPainter((Sink) proto);
                if (!bp.ensureWithinBounds(new Point(bp.getRoomItem().getX(),bp.getRoomItem().getY()), bp.getRoomItem().getPixelDimensions(), roomView)) {
                    JOptionPane.showMessageDialog(null, "Your pasted object is out of room", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                roomView.addPainter(bp);

                DraftTree draftTree = MainFrame.getInstance().getDraftTree();

                DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());

                MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, (RoomItem) proto);
            }else if(proto instanceof Boiler){
                BoilerPainter bp = new BoilerPainter((Boiler) proto);
                if (!bp.ensureWithinBounds(new Point(bp.getRoomItem().getX(),bp.getRoomItem().getY()), bp.getRoomItem().getPixelDimensions(), roomView)) {
                    JOptionPane.showMessageDialog(null, "Your pasted object is out of room", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                roomView.addPainter(bp);

                DraftTree draftTree = MainFrame.getInstance().getDraftTree();

                DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());

                MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, (RoomItem) proto);
            }else if(proto instanceof Table){
                TablePainter bp = new TablePainter((Table) proto);
                if (!bp.ensureWithinBounds(new Point(bp.getRoomItem().getX(),bp.getRoomItem().getY()), bp.getRoomItem().getPixelDimensions(), roomView)) {
                    JOptionPane.showMessageDialog(null, "Your pasted object is out of room", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                roomView.addPainter(bp);

                DraftTree draftTree = MainFrame.getInstance().getDraftTree();

                DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());

                MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, (RoomItem) proto);
            }else {
                DoorPainter bp = new DoorPainter((Door) proto);
                if (!bp.ensureWithinBounds(new Point(bp.getRoomItem().getX(),bp.getRoomItem().getY()), bp.getRoomItem().getPixelDimensions(), roomView)) {
                    JOptionPane.showMessageDialog(null, "Your pasted object is out of room", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                roomView.addPainter(bp);

                DraftTree draftTree = MainFrame.getInstance().getDraftTree();

                DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());

                MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, (RoomItem) proto);
            }
        }
        roomView.getClipboard().clear();
        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD, (Room) roomView.getRoom());
        roomView.getRoom().notifySubscribers(syncEvent);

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
