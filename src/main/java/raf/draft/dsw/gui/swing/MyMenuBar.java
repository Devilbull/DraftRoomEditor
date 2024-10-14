package raf.draft.dsw.gui.swing;

import raf.draft.dsw.gui.swing.controller.AboutUsAction;
import raf.draft.dsw.gui.swing.controller.ExitAction;

import javax.swing.*;
import java.awt.event.KeyEvent;

public class MyMenuBar extends JMenuBar {
    public MyMenuBar(){
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);
        ExitAction ea = new ExitAction();

        fileMenu.add(ea);

        JMenu moreMenu = new JMenu("More");
        AboutUsAction abUs = new AboutUsAction();
        moreMenu.add(abUs);

        add(fileMenu);
        add(moreMenu);
    }
}
