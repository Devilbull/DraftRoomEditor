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
        int scaledWidth = (int) (pixelDimensions.getWidth() * scale);
        int scaledHeight = (int) (pixelDimensions.getHeight() * scale);

        int offsetX = getOffsetX();
        int offsetY = getOffsetY();

        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(2));

        System.out.println("RoomView: ");
        System.out.println("Scale: " + scale);
        System.out.println("OffsetX: " + offsetX + ", OffsetY: " + offsetY);
        System.out.println("Scaled Room Width: " + scaledWidth + ", Height: " + scaledHeight);

        g2d.drawRect(offsetX, offsetY, scaledWidth, scaledHeight);

        g2d.translate(offsetX, offsetY);
        g2d.scale(scale, scale);

        for (RoomElementPainter painter : painters) {
            painter.paint(g2d, scale, offsetX, offsetY);
        }
    }

    public double getScale() {
        Dimension pixelDimensions = room.getPixelDimensions();
        int panelWidth = getWidth();
        int panelHeight = getHeight();

        double scaleX = (panelWidth / (double) pixelDimensions.width) * zoom;
        double scaleY = (panelHeight / (double) pixelDimensions.height) * zoom;

        return Math.min(scaleX, scaleY);
    }

    public int getOffsetX() {
        double scale = getScale();
        Dimension pixelDimensions = room.getPixelDimensions();
        int scaledWidth = (int) (pixelDimensions.getWidth() * scale);

        int panelWidth = getWidth();
        return (panelWidth - scaledWidth) / 2;
    }

    public int getOffsetY() {
        double scale = getScale();
        Dimension pixelDimensions = room.getPixelDimensions();
        int scaledHeight = (int) (pixelDimensions.getHeight() * scale);

        int panelHeight = getHeight();
        return (panelHeight - scaledHeight) / 2;
    }

    public Point2D toLocalCoordinates(Point2D globalPoint) {
        double scale = getScale();

        int offsetX = getOffsetX();
        int offsetY = getOffsetY();

        double localX = (globalPoint.getX() - offsetX) / scale;
        double localY = (globalPoint.getY() - offsetY) / scale;

        System.out.println("toLocalCoordinates:");
        System.out.println("GlobalX: " + globalPoint.getX() + ", GlobalY: " + globalPoint.getY());
        System.out.println("LocalX: " + localX + ", LocalY: " + localY);

        return new Point2D.Double(localX, localY);
    }

    public Point2D toGlobalCoordinates(Point2D localPoint) {
        double globalX = localPoint.getX() * zoom + getX();
        double globalY = localPoint.getY() * zoom + getY();
        return new Point2D.Double(globalX, globalY);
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

//        setPreferredSize(new Dimension((int)((int)Toolkit.getDefaultToolkit().getScreenSize().getWidth()*3*zoom), (int)((int)Toolkit.getDefaultToolkit().getScreenSize().getHeight()*3*zoom)));
        // Рассчитываем масштаб для отображения комнаты
        double scale = getScale();
        Dimension scaledDimensions = new Dimension(
                (int) (getRoom().getPixelDimensions().width * scale),
                (int) (getRoom().getPixelDimensions().height * scale)
        );

        // Устанавливаем размеры roomView с учётом масштаба
        setPreferredSize(scaledDimensions);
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
    }

    public void addPainter(RoomElementPainter painter) {
        painters.add(painter);
//        repaint(); // Osigurajte osvežavanje
    }

    public void clearPainters() {
        painters.clear();
        repaint(); // Očistite i osvežite prikaz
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
