package raf.draft.dsw.gui.swing.view.mainViews;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.listener.MouseRoomListener;
import raf.draft.dsw.message.ChangeType;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.observer.ISubscriber;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.awt.geom.Point2D;

public class RoomView extends JPanel implements ISubscriber<Room> {
    @Getter
    private Room room;
    @Getter
    @Setter
    private String name;
    @Getter
    private TabbedPaneView tabbedPane;
    @Getter
    private double zoom;

    public RoomView(Room room, TabbedPaneView tabbedPane){
        this.room = room;
        this.name = room.getName();
        this.tabbedPane = tabbedPane;
        zoom = 1;

        MouseRoomListener mouseListener = new MouseRoomListener(this);
        addMouseListener(mouseListener);
        addMouseMotionListener(mouseListener);
        addMouseWheelListener(mouseListener);

        room.addSubscriber(this);

    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Dimenzije sobe u pikselima
        Dimension pixelDimensions = room.getPixelDimensions();

        // Vidljiva veličina panela
        int panelWidth = getWidth();
        int panelHeight = getHeight();

        // Izračunaj faktor skaliranja (sa zumiranjem)
        double scaleX = (panelWidth / (double) pixelDimensions.width) * zoom;
        double scaleY = (panelHeight / (double) pixelDimensions.height) * zoom;
        double scale = Math.min(scaleX, scaleY); // Zadrži proporcije

        // Skalirane dimenzije
        int scaledWidth = (int) (pixelDimensions.width * scale);
        int scaledHeight = (int) (pixelDimensions.height * scale);

        // Iscrtavanje pravougaonika (centriran)
        int x = (panelWidth - scaledWidth) / 2;
        int y = (panelHeight - scaledHeight) / 2;
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fillRect(x, y, scaledWidth, scaledHeight);
    }

    @Override
    public void update(Room room) {
        for(RoomView tabElement : tabbedPane.getRooms()) {
            if(tabElement.getRoom().equals(room)){
                System.out.println("Usao");
//               tabbedPane.setTitleAt(tabbedPane.getTabCount()-1,message.getMessage());
                tabElement.repaint();
               this.setName(room.getName());
               tabbedPane.revalidate();
               return;
            }
        }

    }
}
