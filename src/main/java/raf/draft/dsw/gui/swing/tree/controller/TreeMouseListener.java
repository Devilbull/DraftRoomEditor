package raf.draft.dsw.gui.swing.tree.controller;

import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.mainViews.ProjectView;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Project;

import javax.swing.*;
import javax.swing.tree.TreePath;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TreeMouseListener extends MouseAdapter {
    private final JTree tree;

    public TreeMouseListener(JTree tree) {
        this.tree = tree;
    }

    @Override
    public void mouseClicked(MouseEvent event) {

        if (event.getClickCount() == 2) {

            TreePath selectedPath = tree.getPathForLocation(event.getX(), event.getY());
            if (selectedPath != null) {
                Object selectedNode = selectedPath.getLastPathComponent();

                if (selectedNode instanceof DraftTreeItem) {
                    DraftTreeItem treeItem = (DraftTreeItem) selectedNode;
                    DraftNode draftNode = treeItem.getDraftNode();

                    if (draftNode instanceof Project) {
                        openTabsForRooms((Project) draftNode);
                    }
                }
            }
        }
    }

    private void openTabsForRooms(Project project) {
        // Пример реализации метода открытия вкладок для комнат
        System.out.println("Opening tabs for rooms in project: " + project.getName());
        // Здесь добавьте вызов метода для открытия вкладок на основе `project`
        ProjectView projectView = MainFrame.getInstance().getDesktop();
        projectView.setupView(project);
    }
}
