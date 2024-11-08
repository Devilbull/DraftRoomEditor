package raf.draft.dsw.gui.swing.controller;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

public class ChangeNodeAction extends AbstractRoomAction {
    public ChangeNodeAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_A, InputEvent.CTRL_DOWN_MASK));
        putValue(SMALL_ICON, loadIcon("/images/author.png",30,30));
        putValue(NAME, "Change Node");
        putValue(SHORT_DESCRIPTION, "Change nodes name, author and path");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selected = MainFrame.getInstance().getDraftTree().getSelectedNode();
        if(selected == null){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NOTHING_SELECTED);
            return;
        }

        if(selected.getDraftNode() instanceof Project project){

            JDialog dialog = new JDialog(MainFrame.getInstance(), "Edit Project", true);
            dialog.setLayout(new GridLayout(4, 2));
            dialog.setSize(400, 200);


            JTextField nameField = new JTextField(project.getName());
            JTextField authorField = new JTextField(project.getAuthor());
            JTextField pathField = new JTextField(project.getResource_path());

            dialog.add(new JLabel("Name:"));
            dialog.add(nameField);
            dialog.add(new JLabel("Author:"));
            dialog.add(authorField);
            dialog.add(new JLabel("Path:"));
            dialog.add(pathField);

            JButton saveButton = new JButton("Save");
            JButton cancelButton = new JButton("Cancel");

            dialog.add(saveButton);
            dialog.add(cancelButton);

            saveButton.addActionListener(_ -> {
                project.setName(nameField.getText());
                project.setAuthor(authorField.getText());
                project.setResource_path(pathField.getText());
                dialog.dispose();
            });

            cancelButton.addActionListener(_ -> dialog.dispose());
            dialog.setLocationRelativeTo(MainFrame.getInstance());
            dialog.setVisible(true);

            (MainFrame.getInstance().getDraftTree()).renameNode(selected);

        }else{
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.CANNOT_EDIT_AUTHOR);

        }

    }

    // We need to make sure we can't name two projects with the same name
    private boolean nameExists(DraftNode node, String newName){

        DraftNode parent = node.getParent();

        for (DraftNode n: ((DraftNodeComposite)parent).getChildDraftNodes()){
            if(n.getName().equals(newName)) return true;

        }
        return false;
    }
}

