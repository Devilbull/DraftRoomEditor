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

        System.out.println("localPosition" + localPosition);

        // If user clicked at another object
        for(RoomElementPainter rep : roomView.getPainters()){
            if(rep.elementAt(localPosition, roomView)){
                return;
            }
        }

        String str = ElementChooser.showElementChooser();

        // Pitamo korisnika za dimenzije objekta (npr. Door, Bed, Sink, itd.)
        Dimension elementDimensions = askForDimensions();
        if (elementDimensions == null) {
            return;
        }

        if (Objects.equals(str, "Bed")) {
            Bed bed = new Bed("bed1", roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(), elementDimensions, 0);
            BedPainter bp = new BedPainter(bed);

            // Checks if object is out of room borders
            if (!bp.ensureWithinBounds(localPosition, bp, roomView)) {
                JOptionPane.showMessageDialog(null, "You cannot create object out of room", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // If another object exist at the same position
            for(RoomElementPainter rep : roomView.getPainters()){
                if(rep.isThereAnotherObject(localPosition, bp, roomView)){
                    JOptionPane.showMessageDialog(null, "There already exists another object", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }


            roomView.addPainter(bp);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();

            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());

            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, bed);

        } else if (Objects.equals(str, "Door")) {
            Door door = new Door("Door", (DraftNode) roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(),
                    elementDimensions, 0);
            DoorPainter doorPainter = new DoorPainter(door);
            roomView.addPainter(doorPainter);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, door);
        } else if (Objects.equals(str, "Sink")) {
            Sink sink = new Sink("Sink", (DraftNode) roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(),
                    elementDimensions, 0);
            SinkPainter sinkPainter = new SinkPainter(sink);
            roomView.addPainter(sinkPainter);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, sink);
        } else if (Objects.equals(str, "Toilet")) {
            Toilet toilet = new Toilet("Toilet", (DraftNode) roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(),
                    elementDimensions, 0);
            ToiletPainter toiletPainter = new ToiletPainter(toilet);
            roomView.addPainter(toiletPainter);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, toilet);
        } else if (Objects.equals(str, "Table")) {
            Table table = new Table("Table", (DraftNode) roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(),
                    elementDimensions, 0);
            TablePainter tablePainter = new TablePainter(table);
            roomView.addPainter(tablePainter);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, table);
        } else if (Objects.equals(str, "Bathtub")) {
            Bathtub bathtub = new Bathtub("Bathtub", (DraftNode) roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(),
                    elementDimensions, 0);
            BathtubPainter bathtubPainter = new BathtubPainter(bathtub);
            roomView.addPainter(bathtubPainter);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, bathtub);
        } else if (Objects.equals(str, "Boiler")) {
            Boiler boiler = new Boiler("Boiler", (DraftNode) roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(),
                    elementDimensions, 0);
            BoilerPainter boilerPainter = new BoilerPainter(boiler);
            roomView.addPainter(boilerPainter);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, boiler);
        } else if (Objects.equals(str, "Wardrobe")) {
            Wardrobe wardrobe = new Wardrobe("Wardrobe", (DraftNode) roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(),
                    elementDimensions, 0);
            WardrobePainter wardrobePainter = new WardrobePainter(wardrobe);
            roomView.addPainter(wardrobePainter);

            DraftTree draftTree = MainFrame.getInstance().getDraftTree();
            DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
            MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, wardrobe);
        } else if (Objects.equals(str, "WashingMachine")) {
            WashingMachine washingMachine = new WashingMachine("WashingMachine", (DraftNode) roomView.getRoom(),
                    (int) localPosition.getX(), (int) localPosition.getY(),
                    elementDimensions, 0);
            WashingMachinePainter washingMachinePainter = new WashingMachinePainter(washingMachine);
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

    private Dimension askForDimensions() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));

        JTextField widthField = new JTextField();
        JTextField heightField = new JTextField();

        panel.add(new JLabel("Width (in cm):"));
        panel.add(widthField);
        panel.add(new JLabel("Height (in cm):"));
        panel.add(heightField);

        int result = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Enter Bed Dimensions",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            try {
                int width = Integer.parseInt(widthField.getText());
                int height = Integer.parseInt(heightField.getText());

                if (width <= 0 || height <= 0) {
                    JOptionPane.showMessageDialog(null, "Dimensions must be positive numbers.", "Error", JOptionPane.ERROR_MESSAGE);
                    return askForDimensions();
                }

                return new Dimension(width, height);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter valid numeric values.", "Error", JOptionPane.ERROR_MESSAGE);
                return askForDimensions();
            }
        }

        return null;
    }
}
