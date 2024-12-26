package raf.draft.dsw.gui.swing.controller.serializerAction;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.controller.AbstractRoomAction;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.json.Json;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;

public class LoadTemplateAction  extends AbstractRoomAction {
    public LoadTemplateAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/load_template.png", 30, 30));
        putValue(NAME, "Load Room Template");
        putValue(SHORT_DESCRIPTION, "Load selected Room Template");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selected = MainFrame.getInstance().getDraftTree().getSelectedNode();

        if (selected == null) return;

        if(!(selected.getDraftNode() instanceof Room)) {
            ApplicationFramework.getInstance()
                    .getMessageGenerator()
                    .generateMessage(ErrorType.SELECT_ROOM);
            return;
        }
        Room room = (Room) selected.getDraftNode();
        DraftNode room_parent = room.getParent();
        MainFrame.getInstance().getDraftTree().removeNode(selected);

        File roomTemplateFile = MainFrame.getInstance().displayFileChooser("open template");

        if (roomTemplateFile == null) return;

        Json json = new Json();

        Room newRoom;

        try {
            newRoom = json.parseToRoom(roomTemplateFile, room_parent);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }

        Project project = null;
        if (newRoom.getParent() instanceof Project) {
            project = (Project) newRoom.getParent();
        } else if (newRoom.getParent().getParent() instanceof Project) {
            project = (Project) newRoom.getParent().getParent();
        }

        MainFrame.getInstance().getDesktop().setupView(project);

        MainFrame.getInstance().setVisible(true);

        MainFrame.getInstance().getDesktop().getTabbedPane().addExistingRoomItems(newRoom);
    }
}
