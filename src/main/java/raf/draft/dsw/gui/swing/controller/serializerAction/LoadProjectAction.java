package raf.draft.dsw.gui.swing.controller.serializerAction;

import raf.draft.dsw.gui.swing.controller.AbstractRoomAction;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.json.Json;
import raf.draft.dsw.model.structures.Project;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;

public class LoadProjectAction extends AbstractRoomAction {

    public LoadProjectAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_L, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/load.png", 30, 30));
        putValue(NAME, "Load Project");
        putValue(SHORT_DESCRIPTION, "Load selected project");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        File projectFile = MainFrame.getInstance().displayFileChooser("open");

        if (projectFile == null) return;

        Json json = new Json();

        Project newProject;

        try {
            newProject = json.parseToProject(projectFile);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
        MainFrame.getInstance().getDesktop().setupView(newProject);

        MainFrame.getInstance().setVisible(true);

        MainFrame.getInstance().getDesktop().getTabbedPane().addExistingRoomItems(null);
    }

}
