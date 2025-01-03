package raf.draft.dsw.gui.swing.view.mainViews;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.command.CommandManager;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.painters.ResizePainter;
import raf.draft.dsw.gui.swing.view.painters.RoomElementPainter;
import raf.draft.dsw.gui.swing.view.painters.SelectionPainter;
import raf.draft.dsw.listener.MouseRoomListener;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.items.Prototype;
import raf.draft.dsw.model.sync.SyncEvent;
import raf.draft.dsw.observer.ISubscriber;
import raf.draft.dsw.state.states.ResizeState;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@Getter
public class RoomView extends JPanel implements ISubscriber<SyncEvent> {
    @Getter
    private CommandManager commandManager = new CommandManager();
    private Room room;

    @Setter
    private String name;

    private TabbedPaneView tabbedPane;
    private double oldScale = 0;

    @Setter
    private double zoom;
    @Getter
    private ArrayList<Prototype> clipboard = new ArrayList<>();

    private ArrayList<RoomElementPainter> selectedElements = new ArrayList<>();
    // selectionList = ListPainter
    private ArrayList<RoomElementPainter> painters = new ArrayList<>();
    @Setter

    private Point2D zoomPoint = new Point2D.Double();

    private Map<String, Integer> elementCounters = new HashMap<>();

    public RoomView(Room room, TabbedPaneView tabbedPane){
        this.room = room;
        this.room.setRoomView(this);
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

        Dimension pixelDimensions = room.getPixelDimensions();
        int panelWidth = getWidth();
        int panelHeight = getHeight();

        double scale = getScale();

        int scaledWidth = (int) (pixelDimensions.width * scale);
        int scaledHeight = (int) (pixelDimensions.height * scale);

        int x = (panelWidth - scaledWidth) / 2;
        int y = (panelHeight - scaledHeight) / 2;

        room.setX(x);
        room.setY(y);
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawRect(x, y, scaledWidth, scaledHeight);

        for (RoomElementPainter painter : painters) {
            painter.paint(g2d,scale,oldScale);
        }
        oldScale = scale;
    }
    public double getScale() {
        Dimension pixelDimensions = room.getPixelDimensions();
        int panelWidth = getWidth();
        int panelHeight = getHeight();
        double scaleX = (panelWidth / (double) pixelDimensions.width) ;
        double scaleY = (panelHeight / (double) pixelDimensions.height) ;
        return Math.min(scaleX, scaleY);
    }
    public void zoomIn() {
        setZoom(zoom*1.1);
    }
    public void zoomOut() {
        setZoom(zoom/1.1);
    }
    public void setZoom(double zoom) {
        if(zoom > 2)
            this.zoom = 2;
        else if (zoom < 0.5)
            this.zoom = 0.5;
        else
            this.zoom = zoom;

        setPreferredSize(new Dimension((int)((int)Toolkit.getDefaultToolkit().getScreenSize().getWidth()*3*zoom), (int)((int)Toolkit.getDefaultToolkit().getScreenSize().getHeight()*3*zoom)));
        repaint();
    }

    @Override
    public void update(SyncEvent syncEvent) {
        MainFrame.getInstance().getDesktop().getTabbedPane().getProject().makeChange();

        if (MainFrame.getInstance().getDesktop().getStateManager().getCurrentState() != MainFrame.getInstance().getDesktop().getStateManager().getResizeState()) {
            painters.removeIf(rep -> rep instanceof ResizePainter);
        }

        if (syncEvent.getEventType() == SyncEvent.EventType.RELOAD) {
            this.setName(room.getName());
            tabbedPane.changeTabName(this);

            for(RoomView tabElement : tabbedPane.getRooms()) {
                if(tabElement.getRoom().equals(room)){
                    tabElement.repaint();
                }
            }
        } else if (syncEvent.getEventType() == SyncEvent.EventType.REMOVE_ROOM_ITEM) {
            for (RoomElementPainter painter : painters) {
                // Painter might be SelectionPainter and ResizePainter, so it has roomItem = null, so it may call error
                if (painter.getRoomItem() != null) {
                    if ((painter.getRoomItem()).equals(syncEvent.getRoomItem())){
                        this.removePainter(painter);
                        break;
                    }
                }

            }
        }

        repaint();
    }

    public void addPainter(RoomElementPainter painter) {
        painters.add(painter);
//        repaint(); // Osigurajte osvežavanje
    }

    public void removePainter(RoomElementPainter painter) {
        painters.remove(painter);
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
    //More than one element selected
    public void removeAllSelectionPainters() {
        painters.removeIf(rep -> rep instanceof SelectionPainter);
        repaint();
    }
    //For single element selected
    public void popSelectionPainter() {
        if (!painters.isEmpty() && painters.get(painters.size() - 1) instanceof SelectionPainter)
            painters.remove(painters.size() - 1);
    }



    public int getNextElementCount(String elementType) {
        elementCounters.putIfAbsent(elementType, 0);
        int nextCount = elementCounters.get(elementType) + 1;
        elementCounters.put(elementType, nextCount);
        return nextCount;
    }

    public void decreaseElementCount(String elementType) {
        if (elementCounters.containsKey(elementType)) {
            int count = elementCounters.get(elementType) - 1;
            if (count <= 0) {
                elementCounters.remove(elementType);
            } else {
                elementCounters.put(elementType, count);
            }
        }
    }
}
