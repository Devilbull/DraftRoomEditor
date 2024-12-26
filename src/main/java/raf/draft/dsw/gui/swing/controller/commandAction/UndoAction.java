package raf.draft.dsw.gui.swing.controller.commandAction;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.controller.AbstractRoomAction;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class UndoAction extends AbstractRoomAction {
    public UndoAction() {
        setEnabled(false);
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_Y, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/undo.png",20,20));
        putValue(NAME, "Undo");
        putValue(SHORT_DESCRIPTION, "Undo a done action");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        RoomView currentRoomView = MainFrame.getInstance().getDesktop().getTabbedPane().getCurrentRoomView();
        if (currentRoomView != null) {
            currentRoomView.getCommandManager().undoCommand();
        }
    }
}
