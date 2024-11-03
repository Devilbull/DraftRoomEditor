package raf.draft.dsw.gui.swing.controller;

import com.sun.tools.javac.Main;
import raf.draft.dsw.gui.swing.tree.DraftTreeImplementation;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class DeleteNodeAction extends AbstractRoomAction{

    public DeleteNodeAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/bin.png",30,30));
        putValue(NAME, "Delete node");
        putValue(SHORT_DESCRIPTION, "Delete nodes in tree project");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selected = MainFrame.getInstance().getDraftTree().getSelectedNode();
        if(selected == null){
            JOptionPane.showMessageDialog(MainFrame.getInstance(),"Nothing is selected","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        ((DraftTreeImplementation) MainFrame.getInstance().getDraftTree()).removeChild(selected);
    }
}
