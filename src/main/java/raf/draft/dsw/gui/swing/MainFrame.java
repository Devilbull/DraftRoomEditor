package raf.draft.dsw.gui.swing;

import raf.draft.dsw.observer.ISubscriber;

import javax.swing.JOptionPane;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame implements ISubscriber {
    //buduca polja za sve komponente view-a na glavnom prozoru
    private static MainFrame instance;

    private MainFrame(){
        initialize();
    }

    public static MainFrame getInstance(){
        if(instance == null){
            instance = new MainFrame();
        }
        return instance;
    }


    /**
     *  What should be as a parentComponent in showMessageDialog() ?
     *  Is this implementation correct with PublisherSubscriber pattern ?
     *  Is Object object here should be a Message object? How it links with ErrorType?
     *
     * @author ershov
     * @date 29.10.24.
     */
    @Override
    public void update(Object object, Enum e) {
        JOptionPane.showMessageDialog(this, e, "Error", JOptionPane.INFORMATION_MESSAGE);
    }

    private void initialize(){
        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screenSize = kit.getScreenSize();
        int screenHeight = screenSize.height;
        int screenWidth = screenSize.width;
        setSize(screenWidth / 2, screenHeight / 2);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("DraftRoom");

        MyMenuBar menu = new MyMenuBar();
        setJMenuBar(menu);

        MyToolBar toolBar = new MyToolBar();
        add(toolBar, BorderLayout.NORTH);

    }
}
