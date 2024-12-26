package raf.draft.dsw.gui.swing.view.mainViews;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.command.CommandManager;
import raf.draft.dsw.command.commands.AddCommand;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.controller.ActionType;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.items.RoomItem;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class TabbedPaneView extends JTabbedPane {
    @Setter
    @Getter
    private Project project;
    private String author;
    @Getter
    private ArrayList<RoomView> rooms = new ArrayList<>();
    private Map<Building, Color> buildingColors = new HashMap<>();
    @Getter
    private ProjectView projectView;

    public TabbedPaneView(ProjectView projectView) {
        super(JTabbedPane.TOP, JTabbedPane.SCROLL_TAB_LAYOUT);
        this.projectView = projectView;

        addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                RoomView currentRoomView = getCurrentRoomView();
                if (currentRoomView != null) {
                    updateUndoRedoState(currentRoomView.getCommandManager());
                }
            }
        });
    }

    private void updateUndoRedoState(CommandManager commandManager) {
        MainFrame mainFrame = MainFrame.getInstance();
        mainFrame.getActionManager().getAction(ActionType.UNDO).setEnabled(commandManager.canUndo());
        mainFrame.getActionManager().getAction(ActionType.REDO).setEnabled(commandManager.canRedo());
    }

    public void loadProject(Project project) {
        this.project = project;
        loadRooms();
        addTabs();

        revalidate();
    }

    public void clear() {
        for (RoomView tabElement : rooms) {
            remove(tabElement);
        }
        rooms.clear();
        project = null;
    }

    private void addTabs() {
        for(RoomView tabElement : rooms){
            addTab(null ,tabElement);

            JLabel tabLabel = new JLabel(tabElement.getName());
            tabLabel.setOpaque(true);
            tabLabel.setBackground(buildingColors.get(tabElement.getRoom().getParent()));

            setTabComponentAt(getTabCount() - 1, tabLabel);
        }
    }

    public void changeTabName(RoomView updatedTabElement) {

        int tabIndex = rooms.indexOf(updatedTabElement);
        if (tabIndex == -1) {
            System.err.println("RoomView not found in the list of tabs.");
            return;
        }

        JLabel updatedTabLabel = new JLabel(updatedTabElement.getName());
        updatedTabLabel.setOpaque(true);
        updatedTabLabel.setBackground(buildingColors.get(updatedTabElement.getRoom().getParent()));

        setTabComponentAt(tabIndex, updatedTabLabel);
    }


    private void loadRooms() {

        for(DraftNode d : project.getChildDraftNodes()){
            if(d instanceof Room){
                createRoomViews(d);
            }else if(d instanceof Building){
                Building building = (Building)d;

                buildingColors.putIfAbsent(building, generateRandomLightColor());

                for(DraftNode dt : building.getChildDraftNodes()){
                    if(dt instanceof Room){
                        createRoomViews(dt);
                    }
                }
            }
        }
    }

    private void createRoomViews(DraftNode room) {
        if(((Room) room).getSubscribers().isEmpty()) {
            RoomView roomView = new RoomView((Room) room, this);
            rooms.add(roomView);
        }
    }

    /**
     * if room is given -> func adds children only for this room
     * otherwise room is null -> func add chuldren for all existing rooms
     * @param room
     */
    public void addExistingRoomItems(Room room) {
        for (RoomView roomView : rooms) {
            Room currentRoom = roomView.getRoom();

            // skip if current room != given room
            if (room != null && !currentRoom.equals(room)) {
                continue;
            }

            // adding all children to the desktop
            for (DraftNode roomItem : currentRoom.getChildDraftNodes()) {
                RoomItem rI = (RoomItem) roomItem;
                AddCommand addCommand = new AddCommand(
                        roomView,
                        new Point2D.Double(rI.getX(), rI.getY()),
                        rI.getClass().getSimpleName(),
                        rI.getDimensions(),
                        rI
                );
                ApplicationFramework.getInstance().getCommandManager().addCommand(addCommand);
            }
        }
    }


    private Color generateRandomLightColor() {
        Random random = new Random();
        int red = 128 + random.nextInt(128);
        int green = 128 + random.nextInt(128);
        int blue = 128 + random.nextInt(128);
        return new Color(red, green, blue);
    }


    public void removeRoom(DraftNode draftNode){
        for(RoomView tabElement : rooms){
            if(tabElement.getRoom().equals(draftNode)){
                rooms.remove(tabElement);
                remove(tabElement);
                revalidate();
                return;
            }
        }
    }

    public RoomView getCurrentRoomView() {
        int selectedIndex = getSelectedIndex();
        if (selectedIndex >= 0) {
            return (RoomView) getComponentAt(selectedIndex);
        }
        return null;
    }

}
