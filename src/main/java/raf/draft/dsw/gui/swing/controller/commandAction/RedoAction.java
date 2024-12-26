package raf.draft.dsw.gui.swing.controller.commandAction;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.controller.AbstractRoomAction;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class RedoAction extends AbstractRoomAction {
    public RedoAction() {
        setEnabled(false);
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_Z, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/redo.png",20,20));
        putValue(NAME, "Redo");
        putValue(SHORT_DESCRIPTION, "Redo an undone action");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        RoomView currentRoomView = MainFrame.getInstance().getDesktop().getTabbedPane().getCurrentRoomView();
        if (currentRoomView != null) {
            currentRoomView.getCommandManager().doCommand();
        }
    }
}
