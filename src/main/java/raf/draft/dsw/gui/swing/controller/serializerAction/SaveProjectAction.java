package raf.draft.dsw.gui.swing.controller.serializerAction;

import raf.draft.dsw.gui.swing.controller.AbstractRoomAction;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.json.Json;
import raf.draft.dsw.message.ErrorType;

import javax.swing.*;
import javax.swing.filechooser.FileSystemView;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

public class SaveProjectAction extends AbstractRoomAction {
    public SaveProjectAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/save.png", 30, 30));
        putValue(NAME, "Save Project");
        putValue(SHORT_DESCRIPTION, "Save selected project");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selected = MainFrame.getInstance().getDraftTree().getSelectedNode();

        // Check that selected can be only Project
        if (selected == null || !(selected.getDraftNode() instanceof Project) || !((Project) selected.getDraftNode()).isChanged()) return;

        if(!(selected.getDraftNode() instanceof Project project)) {
            ApplicationFramework.getInstance()
                    .getMessageGenerator()
                    .generateMessage(ErrorType.SELECT_PROJECT);
            return;
        }

        File projectFile;

        if (!Objects.equals(((Project) selected.getDraftNode()).getResource_path(), "/"))
            projectFile = new File(((Project) selected.getDraftNode()).getResource_path());
        else {
            projectFile = MainFrame.getInstance().displayFileChooser("save");
            if (projectFile == null) return;
        }

        project.setResource_path(projectFile.getPath());
        Json json = new Json();
        try {
            json.parseProjectToJson(projectFile, project);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
        project.resetChange();
        System.out.println("saved");
    }
}
