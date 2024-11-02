package raf.draft.dsw.gui.swing.controller;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.Random;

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
        if(selected == null){
            JOptionPane.showMessageDialog(MainFrame.getInstance(),"Nothing is selected","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        if(selected.getDraftNode() instanceof ProjectExplorer){
            MainFrame.getInstance().getDraftTree().addChild(selected);
        }else if(selected.getDraftNode() instanceof Project){
            JDialog dialog = new JDialog(MainFrame.getInstance(), "Would you like to add a Building or Room?", true);
            JButton bulidingOp = new JButton("Building");
            JButton roomOp = new JButton("Room");

            final boolean[] bOption = new boolean[1];

            bulidingOp.addActionListener(actionEvent -> {
                bOption[0] = false;
                dialog.dispose();
            });

            roomOp.addActionListener(actionEvent -> {
                    bOption[0] = true;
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

            if(bOption[0]){
                Building building = new Building("",selected.getDraftNode());
                ApplicationFramework.getInstance().getDraftRoomRepository().addChild(
                        (DraftNodeComposite) selected.getDraftNode(), building
                );
            }else {
                Room room = new Room("",selected.getDraftNode());
                ApplicationFramework.getInstance().getDraftRoomRepository().addChild(
                        (DraftNodeComposite) selected.getDraftNode(), room
                );
            }

        }else{
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.CANNOT_ADD_TO_ROOM);
        }

    }
}
