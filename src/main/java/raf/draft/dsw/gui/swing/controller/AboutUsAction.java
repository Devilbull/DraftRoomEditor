package raf.draft.dsw.gui.swing.controller;
import raf.draft.dsw.core.ImageLoader;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class AboutUsAction extends AbstractAction {
    public AboutUsAction() {
        putValue(NAME, "About Us");
        putValue(SHORT_DESCRIPTION, "About Us");
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        //Promeniti slike i error msg

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(1,2));
        panel.add(setLabel("/images/test.jpg", "Milos Vuckovic"));
        panel.add(setLabel("/images/test.jpg", "Aleksej Ersov"));

        JOptionPane.showMessageDialog(null, panel, "About", JOptionPane.PLAIN_MESSAGE);
    }

    private static JLabel setLabel(String imagePath, String name) {
        Icon icon = ImageLoader.loadIcon(imagePath);

        JLabel label = new JLabel(name, icon, JLabel.CENTER);
        label.setHorizontalTextPosition(JLabel.CENTER);
        label.setVerticalTextPosition(JLabel.BOTTOM);

        return label;
    }
}
