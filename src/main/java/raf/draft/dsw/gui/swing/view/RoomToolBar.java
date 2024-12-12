package raf.draft.dsw.gui.swing.view;

import com.sun.tools.javac.Main;
import raf.draft.dsw.gui.swing.controller.ActionType;

import javax.swing.*;

public class RoomToolBar extends JToolBar {
    public RoomToolBar() {
        super(VERTICAL);
        setFloatable(false);

        add(MainFrame.getInstance().getActionManager().getAction(ActionType.SELECT_ELEMENT));
        add(MainFrame.getInstance().getActionManager().getAction(ActionType.MOVE_ELEMENT));
        add(MainFrame.getInstance().getActionManager().getAction(ActionType.ADD_ELEMENT));
        add(MainFrame.getInstance().getActionManager().getAction(ActionType.DELETE_ELEMENT));
        add(MainFrame.getInstance().getActionManager().getAction(ActionType.ROTATE_ELEMENT));
        add(MainFrame.getInstance().getActionManager().getAction(ActionType.RESIZE_ELEMENT));
        add(MainFrame.getInstance().getActionManager().getAction(ActionType.COPY_ELEMENT));
        add(MainFrame.getInstance().getActionManager().getAction(ActionType.PASTE_ELEMENT));
        add(MainFrame.getInstance().getActionManager().getAction(ActionType.EDIT_ROOM));
        add(MainFrame.getInstance().getActionManager().getAction(ActionType.EDIT_ELEMENT));
        add(MainFrame.getInstance().getActionManager().getAction(ActionType.ZOOM));







    }
}
