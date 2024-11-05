package raf.draft.dsw.gui.swing.view.mainViews;

import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.util.ArrayList;

public class TabbedPaneView extends JTabbedPane {
    private Project project;
    private String author;
    private ArrayList<Room> rooms = new ArrayList<Room>();

    public TabbedPaneView(){
        super(JTabbedPane.TOP,JTabbedPane.SCROLL_TAB_LAYOUT);
    }




}
