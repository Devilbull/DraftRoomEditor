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

public class RoomView extends JPanel implements ISubscriber<Room> {
    @Getter
    private Room room;
    @Getter
    @Setter
    private String name;
    @Getter
    private TabbedPaneView tabbedPane;

    public RoomView(Room room, TabbedPaneView tabbedPane){
        this.room = room;
        this.name = room.getName();
        this.tabbedPane = tabbedPane;

        addMouseListener(new MouseRoomListener(this));

        room.addSubscriber(this);
        setBackground(Color.LIGHT_GRAY);
    }

    @Override
    public void update(Room room) {
        System.out.println("Usao");

        for(RoomView tabElement : tabbedPane.getRooms()) {
            System.out.println("Usao");

            if(tabElement.getRoom().equals(room)){
//               tabbedPane.setTitleAt(tabbedPane.getTabCount()-1,message.getMessage());
               this.setName(room.getName());
               tabbedPane.revalidate();
               return;

            }
        }

    }
}
