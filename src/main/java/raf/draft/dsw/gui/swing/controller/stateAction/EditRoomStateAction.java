package raf.draft.dsw.gui.swing.controller.stateAction;

import raf.draft.dsw.gui.swing.controller.AbstractRoomAction;
import raf.draft.dsw.gui.swing.view.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class EditRoomStateAction extends AbstractRoomAction {
    public EditRoomStateAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.ALT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/editRoom.png",30,30));
        putValue(NAME, "Edit Room");
        putValue(SHORT_DESCRIPTION, "Edit room");
    }
    public void actionPerformed(ActionEvent e) {
        System.out.println("Edit Room");
        MainFrame.getInstance().getDesktop().startEditRoomState();
    }
}
