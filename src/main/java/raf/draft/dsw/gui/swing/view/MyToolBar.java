package raf.draft.dsw.gui.swing.view;

import raf.draft.dsw.gui.swing.controller.ExitAction;
import raf.draft.dsw.gui.swing.controller.NewProjectAction;

import javax.swing.*;

public class MyToolBar extends JToolBar {
    public MyToolBar(){
        super(HORIZONTAL);
        setFloatable(false);

        ExitAction ea = new ExitAction();
        NewProjectAction nepa = new NewProjectAction();
        add(ea);
        add(nepa);
    }
}
