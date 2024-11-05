package raf.draft.dsw.gui.swing.view.mainViews;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;

public class RoomView extends JPanel {
    @Getter
    private Room room;
    @Getter
    @Setter
    private String name;

    public RoomView(Room room){
        this.room = room;
        this.name = room.getName();
    }


}
