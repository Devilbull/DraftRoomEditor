package raf.draft.dsw.gui.swing.controller.stateAction;

import raf.draft.dsw.gui.swing.controller.AbstractRoomAction;
import raf.draft.dsw.gui.swing.view.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class EditElementStateAction extends AbstractRoomAction {
    public EditElementStateAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.ALT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/editElement.png",30,30));
        putValue(NAME, "Edit Element");
        putValue(SHORT_DESCRIPTION, "Edit element");
    }
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getDesktop().startEditState();
    }
}
