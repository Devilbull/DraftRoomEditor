package raf.draft.dsw.gui.swing.view.mainViews;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.util.ArrayList;

public class TabbedPaneView extends JTabbedPane {
    @Setter
    @Getter
    private Project project;
    private String author;
    private ArrayList<RoomView> rooms = new ArrayList<>();

    public TabbedPaneView(){
        super(JTabbedPane.TOP,JTabbedPane.SCROLL_TAB_LAYOUT);
    }

    public void loadProject(Project project){
        clear();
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
            addTab(tabElement.getName(),tabElement);
        }
    }

    private void loadRooms() {
        for(DraftNode d : project.getChildDraftNodes()){
            if(d instanceof Room){
               rooms.add( new RoomView((Room)d));
            }else if(d instanceof Building){
                Building building = (Building)d;
                for(DraftNode dt : building.getChildDraftNodes()){
                    if(dt instanceof Room){
                        rooms.add( new RoomView((Room)dt));
                    }
                }
            }
        }
    }

}
