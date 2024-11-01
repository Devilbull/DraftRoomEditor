package raf.draft.dsw.gui.swing.view;

import javax.swing.*;
import java.awt.event.KeyEvent;

import static raf.draft.dsw.gui.swing.controller.ActionType.*;

public class MyMenuBar extends JMenuBar {
    public MyMenuBar(){
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);

        JMenu actionMenu = new JMenu("Action");

        JMenu moreMenu = new JMenu("More");

        fileMenu.add(MainFrame.getInstance().getActionManager().getAction(EXIT));
        moreMenu.add(MainFrame.getInstance().getActionManager().getAction(ABOUT_US));
        actionMenu.add(MainFrame.getInstance().getActionManager().getAction(NEW_PROJECT_ACTION));

        add(fileMenu);
        add(moreMenu);
        add(actionMenu);
    }
}
