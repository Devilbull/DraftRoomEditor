package raf.draft.dsw.gui.swing.view;

import javax.swing.*;
import static raf.draft.dsw.gui.swing.controller.ActionType.*;

public class MyToolBar extends JToolBar {
    public MyToolBar(){
        super(HORIZONTAL);
        setFloatable(false);

        add(MainFrame.getInstance().getActionManager().getAction(EXIT));
        //add(MainFrame.getInstance().getActionManager().getAction(ABOUT_US));
        add(MainFrame.getInstance().getActionManager().getAction(ADD_NODE));
        add(MainFrame.getInstance().getActionManager().getAction(DELETE_NODE));
        add(MainFrame.getInstance().getActionManager().getAction(CHANGE_NODE));
        add(MainFrame.getInstance().getActionManager().getAction(SAVE));
        add(MainFrame.getInstance().getActionManager().getAction(SAVE_AS));
        add(MainFrame.getInstance().getActionManager().getAction(LOAD));
        add(MainFrame.getInstance().getActionManager().getAction(SAVE_TEMPLATE));
        add(MainFrame.getInstance().getActionManager().getAction(LOAD_TEMPLATE));
        add(MainFrame.getInstance().getActionManager().getAction(ORGANIZE_ROOM));

    }
}
