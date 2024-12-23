package raf.draft.dsw.gui.swing.controller.serializerAction;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.controller.AbstractRoomAction;
import raf.draft.dsw.gui.swing.tree.DraftTreeImplementation;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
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

//        LoadUtility.setupConnectionAnchors(newProject);

        DraftTreeItem treeRoot = ((DraftTreeImplementation) MainFrame.getInstance().getDraftTree()).getRoot();
//        MainFrame.getInstance().getDraftTree().generateTree();
        ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer().addChild(newProject);

//        setupListeners(newProject);

//        MainFrame.getInstance().getDesktop().expandRow(0);

    }

//    private void setupListeners(ClassyNode node) {
//        if (node instanceof Project) {
//            for (ClassyNode pkg : ((Project) node).getChildren()) {
//                pkg.addSubscriber(MainFrame.getInstance().getPackageView());
//                setupListeners(pkg);
//            }
//        } else if (node instanceof Package) {
//            for (ClassyNode pkg : ((Package) node).getChildren()) {
//                if (pkg instanceof Package) {
//                    pkg.addSubscriber(MainFrame.getInstance().getPackageView());
//                    setupListeners(pkg);
//                }
//            }
//        }
//    }

}
