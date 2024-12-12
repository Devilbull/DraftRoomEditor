package raf.draft.dsw.gui.swing.controller.stateAction;

import raf.draft.dsw.gui.swing.controller.AbstractRoomAction;
import raf.draft.dsw.gui.swing.view.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class CopyStateAction extends AbstractRoomAction {
    public CopyStateAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/copy2.png",30,30));
        putValue(NAME, "Copy element");
        putValue(SHORT_DESCRIPTION, "Copy element from panel");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getDesktop().startCopyState();
    }
}
