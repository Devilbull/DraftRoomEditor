package raf.draft.dsw.gui.swing.controller.stateAction;

import com.sun.tools.javac.Main;
import raf.draft.dsw.gui.swing.controller.AbstractRoomAction;
import raf.draft.dsw.gui.swing.view.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class ZoomStateAction extends AbstractRoomAction {
    public ZoomStateAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.ALT_MASK));
        putValue(SMALL_ICON, loadIcon("/images/zoom.png",30,30));
        putValue(NAME, "Zoom");
        putValue(SHORT_DESCRIPTION, "Zoom");
    }

    public void actionPerformed(ActionEvent e) {
        MainFrame.getInstance().getDesktop().startZoomState();
    }
}
