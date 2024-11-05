package raf.draft.dsw.gui.swing.view.mainViews;

import raf.draft.dsw.model.structures.Room;

import javax.swing.*;

public class RoomView extends JPanel {
    private Room room;
    private String name;

    public RoomView(Room room){
        this.room = room;
        this.name = room.getName();
    }


}
