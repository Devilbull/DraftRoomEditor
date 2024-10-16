package raf.draft.dsw.gui.swing.controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class AboutUsAction extends AbstractRoomAction {
    public AboutUsAction() {
        putValue(NAME, "About Us");
        putValue(SHORT_DESCRIPTION, "About Us");
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        //Promeniti slike i error msg i promeniti velicinu pop prozora

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(1,2));
        panel.add(setLabel("/images/test.jpg", "Milos Vuckovic",300,400));
        panel.add(setLabel("/images/test.jpg", "Aleksej Ersov",300,400));

        JOptionPane.showMessageDialog(null, panel, "About", JOptionPane.PLAIN_MESSAGE);
    }

    private JLabel setLabel(String imagePath, String name, int width, int height) {
        Icon icon = loadIcon(imagePath, width, height);

        JLabel label = new JLabel(name, icon, JLabel.CENTER);
        label.setHorizontalTextPosition(JLabel.CENTER);
        label.setVerticalTextPosition(JLabel.BOTTOM);

        return label;
    }
}
