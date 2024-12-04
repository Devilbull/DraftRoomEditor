package raf.draft.dsw.model.structures;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.nodes.DraftNodeLeaf;
import raf.draft.dsw.model.structures.items.RoomItem;
import raf.draft.dsw.model.sync.SyncEvent;
import raf.draft.dsw.observer.IPublisher;
import raf.draft.dsw.observer.ISubscriber;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Room extends DraftNodeComposite implements IPublisher<Room> {
    private final ArrayList<ISubscriber<Room>> subscribers = new ArrayList<>();
    @Getter
    @Setter
    private int height = 0;
    @Getter
    @Setter
    private int width = 0;
    public Room(String name, DraftNode parent) {

        super(name, parent);
        //showDimensionInputDialog();
    }

    @Override
    public void addChild(DraftNode node) {
        if(node instanceof RoomItem){
            getChildDraftNodes().add(node);
        }
        else{
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NODE_CANNOT_BE_ADDED);
        }
    }

    @Override
    public void addSubscriber(ISubscriber<Room> subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void removeSubscriber(ISubscriber<Room> subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers(Room room) {
        for(ISubscriber<Room> subscriber : subscribers){
            subscriber.update(room);
        }
    }

    /**
     * Because TabbedPaneView.java realised completely by type Project (all methods requires object Project to do smth) so here we just get Project.
     */
    @Override
    public <Room> Project getProjectNode(Room node) {
        if (node instanceof DraftNode) {
            DraftNode parentNode = ((DraftNode) node).getParent();
            Project projectNode;

            if (parentNode instanceof Building) {
                projectNode = (Project) parentNode.getParent();
            } else {
                projectNode = (Project) parentNode;
            }

            return projectNode;
        }
        return null;
    }

    public int cmToPixels(double cm) {
        final double DPI = Toolkit.getDefaultToolkit().getScreenResolution(); // Dots Per Inch (npr. 96 na standardnom ekranu)
        final double CM_TO_INCH = 0.393701; // 1 cm = 0.393701 inča
        return (int) (cm * CM_TO_INCH * DPI);
    }
    public Dimension getPixelDimensions() {
        return new Dimension(
                cmToPixels(this.width),
                cmToPixels(this.height)
        );
    }

    public  void showDimensionInputDialog() {

        JTextField widthField = new JTextField(5);
        JTextField heightField = new JTextField(5);


        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(2, 2, 5, 5));
        inputPanel.add(new JLabel("Width (cm):"));
        inputPanel.add(widthField);
        inputPanel.add(new JLabel("Height (cm):"));
        inputPanel.add(heightField);


        int result = JOptionPane.showConfirmDialog(
                null,
                inputPanel,
                "Enter room dimension",
                JOptionPane.OK_CANCEL_OPTION
        );
        boolean correctInput = false;

        if (result == JOptionPane.OK_OPTION) {
            try {
                 this.width = Integer.parseInt(widthField.getText());
                 this.height = Integer.parseInt(heightField.getText());

                correctInput = true;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Enter valid numbers!", "ERROR", JOptionPane.ERROR_MESSAGE);
                showDimensionInputDialog();
            }
        }else{
          // MOramo da obrisemo trenutni Room ako kliknemo cancel ili exit na popUp window
          // jer samo ako unesemo validne velicine trebamo da ga napravimo
         //   MainFrame.getInstance().getDraftTree().removeNode(this);
            return;
        }

        if(!correctInput)
            showDimensionInputDialog();
    }
}
