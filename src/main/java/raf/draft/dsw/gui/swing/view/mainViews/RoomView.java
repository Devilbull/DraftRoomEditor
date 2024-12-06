package raf.draft.dsw.gui.swing.view.mainViews;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.gui.swing.view.painters.RoomElementPainter;
import raf.draft.dsw.gui.swing.view.painters.SelectionPainter;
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
import java.util.ArrayList;

public class RoomView extends JPanel implements ISubscriber<Room> {
    @Getter
    private Room room;
    @Getter
    @Setter
    private String name;
    @Getter
    private TabbedPaneView tabbedPane;
    @Getter
    @Setter
    private double zoom;
    @Getter
    private ArrayList<RoomElementPainter> selectedElements = new ArrayList<>();
    // selectionList = ListPainter
    @Getter
    private ArrayList<RoomElementPainter> painters = new ArrayList<>();
    @Setter
    @Getter
    private Point2D zoomPoint = new Point2D.Double(0, 0);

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

        double scale = getScale();
        Dimension pixelDimensions = room.getPixelDimensions();
        int scaledWidth = (int) (pixelDimensions.width * scale);
        int scaledHeight = (int) (pixelDimensions.height * scale);

        int panelWidth = getWidth();
        int panelHeight = getHeight();
        int offsetX = (panelWidth - scaledWidth) / 2; // Смещение по X
        int offsetY = (panelHeight - scaledHeight) / 2; // Смещение по Y

        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawRect(offsetX, offsetY, scaledWidth, scaledHeight);

        g2d.translate(offsetX, offsetY);
        g2d.scale(scale, scale);

        for (RoomElementPainter painter : painters) {
            painter.paint(g2d, scale);
        }
    }


    public void zoomIn() {
        setZoom(zoom*1.1);
    }
    public void zoomOut() {
        setZoom(zoom/1.1);
    }
    public void setZoom(double zoom) {
        if(zoom > 3)
            this.zoom = 3;
        else if (zoom < 0.3)
            this.zoom = 0.3;
        else
            this.zoom = zoom;

        setPreferredSize(new Dimension((int)((int)Toolkit.getDefaultToolkit().getScreenSize().getWidth()*3*zoom), (int)((int)Toolkit.getDefaultToolkit().getScreenSize().getHeight()*3*zoom)));
        repaint();
    }

    @Override
    public void update(Room room) {

        this.setName(room.getName());
        tabbedPane.changeTabName(this);

        for(RoomView tabElement : tabbedPane.getRooms()) {
            if(tabElement.getRoom().equals(room)){
                System.out.println("Usao soba");
//               tabbedPane.setTitleAt(tabbedPane.getTabCount()-1,message.getMessage());
                tabElement.repaint();
                tabbedPane.revalidate();
//                return;
            }
        }

        repaint();
        System.out.println("repaint() se izaziva");

    }

    public void addPainter(RoomElementPainter painter) {
        painters.add(painter);
//        repaint(); // Osigurajte osvežavanje
    }

    public void clearPainters() {
        painters.clear();
        repaint(); // Očistite i osvežite prikaz
    }

    public Point2D toLocalCoordinates(Point2D globalPoint) {
        double scale = getScale();

        Dimension pixelDimensions = room.getPixelDimensions();
        int scaledWidth = (int) (pixelDimensions.width * scale);
        int scaledHeight = (int) (pixelDimensions.height * scale);

        int panelWidth = getWidth();
        int panelHeight = getHeight();
        int offsetX = (panelWidth - scaledWidth) / 2;
        int offsetY = (panelHeight - scaledHeight) / 2;

        double localX = (globalPoint.getX() - offsetX) / scale;
        double localY = (globalPoint.getY() - offsetY) / scale;

        return new Point2D.Double(localX, localY);
    }


    public Point2D toGlobalCoordinates(Point2D localPoint) {
        double globalX = localPoint.getX() * zoom + getX();
        double globalY = localPoint.getY() * zoom + getY();
        return new Point2D.Double(globalX, globalY);
    }

    public double getScale() {
        Dimension pixelDimensions = room.getPixelDimensions();
        int panelWidth = getWidth();
        int panelHeight = getHeight();

        double scaleX = (panelWidth / (double) pixelDimensions.width) * zoom;
        double scaleY = (panelHeight / (double) pixelDimensions.height) * zoom;

        return Math.min(scaleX, scaleY);
    }

    //Selection Methods
    public void selectElement(RoomElementPainter rep) {
        if (!this.selectedElements.contains(rep)
                && !(rep instanceof SelectionPainter)) {
            this.selectedElements.add(rep);
        }
    }
    public void removeAllSelectionPainters() {
        painters.removeIf(dep -> dep instanceof SelectionPainter);
        repaint();
    }


}
