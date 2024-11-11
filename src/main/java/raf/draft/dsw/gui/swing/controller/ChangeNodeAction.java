package raf.draft.dsw.gui.swing.controller;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.core.NodeUtils;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.util.function.Consumer;

public class ChangeNodeAction extends AbstractRoomAction {
    public ChangeNodeAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_A, InputEvent.CTRL_DOWN_MASK));
        putValue(SMALL_ICON, loadIcon("/images/author.png", 30, 30));
        putValue(NAME, "Change Node");
        putValue(SHORT_DESCRIPTION, "Change node's name, author, and path");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selected = MainFrame.getInstance().getDraftTree().getSelectedNode();

        if (selected == null) {
            NodeUtils.showError(ErrorType.NOTHING_SELECTED);
            return;
        }

        if (selected.getDraftNode() instanceof Project project) {
            createEditDialog("Edit Project", project.getName(), project.getAuthor(), project.getResource_path(),
                    newValues -> {
                        if (NodeUtils.nameExists(project, newValues[0])) {
                            NodeUtils.showError(ErrorType.NAME_EXISTS);
                            return;
                        }
                        if(newValues[0].isEmpty()){
                            NodeUtils.showError(ErrorType.NAME_CANNOT_BE_EMPTY);
                            System.out.println("USao");
                            return;
                        }

                        project.setName(newValues[0]);
                        project.setAuthor(newValues[1]);
                        project.setResource_path(newValues[2]);
                        MainFrame.getInstance().getDraftTree().renameNode(selected);
                    });
        } else if (selected.getDraftNode() instanceof Building building) {
            createEditDialog("Edit Building", building.getName(), null, null,
                    newValues -> {
                        if (NodeUtils.nameExists(building, newValues[0])) {
                            NodeUtils.showError(ErrorType.NAME_EXISTS);
                            return;
                        }
                        if(newValues[0].isEmpty()){
                            NodeUtils.showError(ErrorType.NAME_CANNOT_BE_EMPTY);
                            return;
                        }
                        building.setName(newValues[0]);
                        MainFrame.getInstance().getDraftTree().renameNode(selected);
                    });
        } else if (selected.getDraftNode() instanceof Room room) {
            createEditDialog("Edit Room", room.getName(), null, null,
                    newValues -> {
                        if (NodeUtils.nameExists(room, newValues[0])) {
                            NodeUtils.showError(ErrorType.NAME_EXISTS);
                            return;
                        }
                        if(newValues[0].isEmpty()){
                            NodeUtils.showError(ErrorType.NAME_CANNOT_BE_EMPTY);
                            return;
                        }
                        room.setName(newValues[0]);
                        MainFrame.getInstance().getDraftTree().renameNode(selected);
                    });
        } else {
            NodeUtils.showError(ErrorType.NODE_CANNOT_BE_RENAMED);
        }
    }

    private void createEditDialog(String title, String name, String author, String path, Consumer<String[]> onSave) {
        JDialog dialog = new JDialog(MainFrame.getInstance(), title, true);
        dialog.setLayout(new GridLayout(4, 2));
        dialog.setSize(400, 200);

        JTextField nameField = new JTextField(name);
        JTextField authorField = author != null ? new JTextField(author) : null;
        JTextField pathField = path != null ? new JTextField(path) : null;

        dialog.add(new JLabel("Name:"));
        dialog.add(nameField);

        if (authorField != null) {
            dialog.add(new JLabel("Author:"));
            dialog.add(authorField);
        }

        if (pathField != null) {
            dialog.add(new JLabel("Path:"));
            dialog.add(pathField);
        }

        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");

        dialog.add(saveButton);
        dialog.add(cancelButton);

        saveButton.addActionListener(_ -> {
            String[] values = new String[] {
                    nameField.getText(),
                    authorField != null ? authorField.getText() : null,
                    pathField != null ? pathField.getText() : null
            };
            onSave.accept(values);
            dialog.dispose();
        });

        cancelButton.addActionListener(_ -> dialog.dispose());
        dialog.setLocationRelativeTo(MainFrame.getInstance());
        dialog.setVisible(true);
    }
}
