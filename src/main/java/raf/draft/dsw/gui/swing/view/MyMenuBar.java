package raf.draft.dsw.gui.swing.view;

import raf.draft.dsw.gui.swing.controller.ActionManager;
import raf.draft.dsw.gui.swing.controller.ActionType;

import javax.swing.*;
import java.awt.event.KeyEvent;

public class MyMenuBar extends JMenuBar {
    public MyMenuBar(){
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);


        JMenu moreMenu = new JMenu("More");

        ActionManager actionManager = new ActionManager();
        Action exitAction = actionManager.getAction(ActionType.EXIT);
        Action aboutUsAction = actionManager.getAction(ActionType.ABOUT_US);

        fileMenu.add(exitAction);
        moreMenu.add(aboutUsAction);

        add(fileMenu);
        add(moreMenu);
    }
}
