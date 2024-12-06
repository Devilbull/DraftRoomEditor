package raf.draft.dsw.state.states;

import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.BedPainter;
import raf.draft.dsw.model.structures.items.Bed;
import raf.draft.dsw.state.State;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;

public class AddState implements State {
    @Override
    public void mouseClicked(Point2D position, RoomView roomView) {
        Point2D localPosition = roomView.toLocalCoordinates(position);

        Dimension bedDimensions = askForBedDimensions();
        if (bedDimensions == null) {
            return;
        }

        Bed bed = new Bed("bed1", roomView.getRoom(),
                (int) localPosition.getX(), (int) localPosition.getY(),
                bedDimensions, 0);

        BedPainter bp = new BedPainter(bed);
        bp.ensureWithinBounds(roomView.getRoom().getPixelDimensions());

        roomView.addPainter(bp);

        DraftTree draftTree = MainFrame.getInstance().getDraftTree();
        DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), roomView.getRoom());
        MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, bed);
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

    private Dimension askForBedDimensions() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));

        JTextField widthField = new JTextField();
        JTextField heightField = new JTextField();

        panel.add(new JLabel("Width (in pixels):"));
        panel.add(widthField);
        panel.add(new JLabel("Height (in pixels):"));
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
                    return askForBedDimensions();
                }

                return new Dimension(width, height);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter valid numeric values.", "Error", JOptionPane.ERROR_MESSAGE);
                return askForBedDimensions();
            }
        }

        return null;
    }
}
