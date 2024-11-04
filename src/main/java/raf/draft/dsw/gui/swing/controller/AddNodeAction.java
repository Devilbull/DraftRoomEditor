package raf.draft.dsw.gui.swing.controller;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.core.DraftNodeContext;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.ProjectExplorer;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.concurrent.atomic.AtomicBoolean;

public class AddNodeAction extends AbstractRoomAction{

    public AddNodeAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/plus.png",30,30));
        putValue(NAME, "Add node");
        putValue(SHORT_DESCRIPTION, "Add nodes to tree project");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        DraftTreeItem selected = MainFrame.getInstance().getDraftTree().getSelectedNode();
        DraftNode node = selected.getDraftNode();

        if(selected == null){
            JOptionPane.showMessageDialog(MainFrame.getInstance(),"Nothing is selected","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (node instanceof ProjectExplorer) {
            addChildToTree(selected);
        } else if (node instanceof Project) {
            handleProjectNode(selected);
        } else if (node instanceof Building) {
            handleBuildingNode(selected);
        } else {
            handleInvalidNode();
        }

    }

    private void addChildToTree(DraftTreeItem selected) {
        MainFrame.getInstance().getDraftTree().addChild(selected);
    }

    private void handleProjectNode(DraftTreeItem selected) {
        askUserBuildingOrRoom();
        addChildToTree(selected);
    }

    private void handleBuildingNode(DraftTreeItem selected) {
        DraftNodeContext.getInstance().setRoom(true);
        addChildToTree(selected);
    }

    private void handleInvalidNode() {
        ApplicationFramework.getInstance()
                .getMessageGenerator()
                .generateMessage(ErrorType.CANNOT_ADD_TO_ROOM);
    }

    /**
     * Ask user what he wants to choose Building or Room and save value to core.DraftNodeContext.java
     */
    private static void askUserBuildingOrRoom() {
        JDialog dialog = new JDialog(MainFrame.getInstance(), "Would you like to add a Building or Room?", true);
        JButton bulidingOp = new JButton("Building");
        JButton roomOp = new JButton("Room");
        AtomicBoolean clicked = new AtomicBoolean(false);


        bulidingOp.addActionListener(actionEvent -> {
            DraftNodeContext.getInstance().setRoom(false);
            clicked.set(true);
            dialog.dispose();
        });

        roomOp.addActionListener(actionEvent -> {
            DraftNodeContext.getInstance().setRoom(true);
            clicked.set(true);
            dialog.dispose();
        });

        JPanel panel = new JPanel();
        panel.add(bulidingOp);
        panel.add(roomOp);

        dialog.getContentPane().add(panel);
        dialog.pack();
        dialog.setLocationRelativeTo(MainFrame.getInstance());
        dialog.setSize(300, 100);
        dialog.setVisible(true);
    }
}
