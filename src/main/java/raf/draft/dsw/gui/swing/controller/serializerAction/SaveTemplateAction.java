package raf.draft.dsw.gui.swing.controller.serializerAction;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.controller.AbstractRoomAction;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.json.Json;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class SaveTemplateAction extends AbstractRoomAction {
    public SaveTemplateAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/save_template.png", 30, 30));
        putValue(NAME, "Save Room Template");
        putValue(SHORT_DESCRIPTION, "Save selected room template");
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

        File templateFile = (Paths.get("src/main/resources/templates", room.getName())).toAbsolutePath().toFile();

        try {
            Files.createFile(templateFile.toPath());
        } catch (FileAlreadyExistsException ex) {
            ApplicationFramework.getInstance()
                    .getMessageGenerator()
                    .generateMessage(ErrorType.FILE_ALREADY_EXISTS);
            return;
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }

        Json json = new Json();
        try {
            json.parseRoomToTemplate(templateFile, room);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }

        System.out.println("Room Template Saved");
    }
}
