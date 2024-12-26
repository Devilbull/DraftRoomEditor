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
        fileMenu.add(MainFrame.getInstance().getActionManager().getAction(SAVE));
        fileMenu.add(MainFrame.getInstance().getActionManager().getAction(SAVE_AS));
        fileMenu.add(MainFrame.getInstance().getActionManager().getAction(LOAD));
        fileMenu.add(MainFrame.getInstance().getActionManager().getAction(SAVE_TEMPLATE));
        fileMenu.add(MainFrame.getInstance().getActionManager().getAction(LOAD_TEMPLATE));
        moreMenu.add(MainFrame.getInstance().getActionManager().getAction(ABOUT_US));
        actionMenu.add(MainFrame.getInstance().getActionManager().getAction(ADD_NODE));
        actionMenu.add(MainFrame.getInstance().getActionManager().getAction(DELETE_NODE));
        actionMenu.add(MainFrame.getInstance().getActionManager().getAction(CHANGE_NODE));
        add(fileMenu);
        add(moreMenu);
        add(actionMenu);
    }
}
