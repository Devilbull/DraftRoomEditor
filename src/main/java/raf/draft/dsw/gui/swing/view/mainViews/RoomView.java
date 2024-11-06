package raf.draft.dsw.gui.swing.view.mainViews;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.message.ChangeType;
import raf.draft.dsw.message.generator.Message;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.observer.ISubscriber;

import javax.swing.*;

public class RoomView extends JPanel implements ISubscriber {
    @Getter
    private Room room;
    @Getter
    @Setter
    private String name;
    private TabbedPaneView tabbedPane;

    public RoomView(Room room, TabbedPaneView tabbedPane){
        this.room = room;
        this.name = room.getName();
        this.tabbedPane = tabbedPane;
        room.addSubscriber(this);
    }


    @Override
    public void update(Message message) {
        System.out.println("Usao");
        if (message.getType().equals(ChangeType.RENAME)) {
            for(RoomView tabElement : tabbedPane.getRooms()){
                System.out.println("Usao");
                if(tabElement.getRoom().equals(this)){
                   tabbedPane.setTitleAt(tabbedPane.getTabCount()-1,message.getMessage());
                   this.setName(message.getMessage());
                   tabbedPane.revalidate();
                    return;
                }
            }

            }


    }
}
