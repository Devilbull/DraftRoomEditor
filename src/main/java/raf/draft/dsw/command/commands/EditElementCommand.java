package raf.draft.dsw.command.commands;

import raf.draft.dsw.command.AbstractCommand;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.RoomElementPainter;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.sync.SyncEvent;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Point2D;

public class EditElementCommand extends AbstractCommand {
    private RoomView roomView;
    private Point2D location;
    private Point2D originalPosition = null;
    private Dimension originalDimension = null;
    private Point2D newPosition = null;
    private RoomElementPainter ogPainter = null;
    private Dimension dimension;
    private boolean fistTime = false;
    public EditElementCommand(RoomView roomView, Point2D location) {
        this.roomView = roomView;
        this.location = location;

    }

    @Override
    public void doCommand() {
        int i = 0;
        for(RoomElementPainter rep : roomView.getPainters()){
            if(rep.elementAt(location, roomView)){
                if(!fistTime){
                    dimension = askForProperties(rep);
                    fistTime = true;
                }
                Dimension newElementDimensions = dimension;
                if (newElementDimensions == null) {
                    return;
                }
                rep.getRoomItem().setDimensions(newElementDimensions);
                rep.getRoomItem().getPixelDimensions();

                rep.getRoomItem().setX((int) newPosition.getX());
                rep.getRoomItem().setY((int) newPosition.getY());
                boolean exists = false;
                int j = 0;
                for(RoomElementPainter rep2 : roomView.getPainters()){
                    boolean x = rep2.elementAt(newPosition, roomView);
                    boolean y = i != j;
                    if( y && x){
                        exists = true;
                        break;
                    }
                    j++;
                }


                if(!rep.ensureWithinBounds(newPosition,rep.getRoomItem().getPixelDimensions(),roomView) || exists){
                    rep.getRoomItem().setX((int) originalPosition.getX());
                    rep.getRoomItem().setY((int) originalPosition.getY());
                    rep.getRoomItem().setDimensions(originalDimension);
                    rep.getRoomItem().getPixelDimensions();
                    JOptionPane.showMessageDialog(null, "You cannot set your object there", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                ogPainter = rep;

            }
            i++;
        }

        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD, (Room) roomView.getRoom());
        roomView.getRoom().notifySubscribers(syncEvent);
    }

    @Override
    public void undoCommand() {
        if(ogPainter == null)
            return;
        ogPainter.getRoomItem().setX((int) originalPosition.getX());
        ogPainter.getRoomItem().setY((int) originalPosition.getY());
        ogPainter.getRoomItem().setDimensions(originalDimension);
        ogPainter.getRoomItem().getPixelDimensions();
        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD, (Room) roomView.getRoom());
        roomView.getRoom().notifySubscribers(syncEvent);
    }

    public  Dimension askForProperties(RoomElementPainter painter) {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));


        int currentX = painter.getRoomItem().getX();
        int currentY = painter.getRoomItem().getY();
        int currentWidth = painter.getRoomItem().getDimensions().width;
        int currentHeight = painter.getRoomItem().getDimensions().height;

        originalPosition = new Point2D.Double(currentX, currentY);
        originalDimension = new Dimension(currentWidth, currentHeight);


        JTextField xField = new JTextField(String.valueOf(currentX));
        JTextField yField = new JTextField(String.valueOf(currentY));
        JTextField widthField = new JTextField(String.valueOf(currentWidth));
        JTextField heightField = new JTextField(String.valueOf(currentHeight));


        panel.add(new JLabel("X (in cm):"));
        panel.add(xField);
        panel.add(new JLabel("Y (in cm):"));
        panel.add(yField);
        panel.add(new JLabel("Width (in cm):"));
        panel.add(widthField);
        panel.add(new JLabel("Height (in cm):"));
        panel.add(heightField);


        int result = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Enter Room Element Properties",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            try {

                int x = Integer.parseInt(xField.getText());
                int y = Integer.parseInt(yField.getText());
                int width = Integer.parseInt(widthField.getText());
                int height = Integer.parseInt(heightField.getText());





                if (x < 0 || y < 0 || width <= 0 || height <= 0) {
                    JOptionPane.showMessageDialog(null, "X, Y must be non-negative and Width, Height must be positive numbers.", "Error", JOptionPane.ERROR_MESSAGE);
                    return askForProperties(painter);
                }
                newPosition = new Point2D.Double(x, y);


                return new Dimension(width, height);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter valid numeric values.", "Error", JOptionPane.ERROR_MESSAGE);
                return askForProperties(painter);
            }
        }

        return null;
    }

}
