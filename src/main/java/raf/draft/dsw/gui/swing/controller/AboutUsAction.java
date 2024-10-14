package raf.draft.dsw.gui.swing.controller;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.net.URL;

public class AboutUsAction extends AbstractAction {
    public AboutUsAction() {
        putValue(NAME, "About Us");
        putValue(SHORT_DESCRIPTION, "About Us");
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        //Promeniti slike i erorr msg
        ImageIcon icon1 = null;
        URL ImageURL1 = getClass().getResource("/images/test.jpg");
        if(ImageURL1 != null)
        {
            Image img = new ImageIcon(ImageURL1).getImage();
            Image newImg = img.getScaledInstance(300,400 , Image.SCALE_SMOOTH);
            icon1 = new ImageIcon(newImg);
        }
        else
        {
            System.err.println("File " + "images/exit.png" + " not found");
        }
        JLabel label1 = new JLabel("Milos Vuckovic", icon1, JLabel.CENTER);
        label1.setHorizontalTextPosition(JLabel.CENTER);
        label1.setVerticalTextPosition(JLabel.BOTTOM);

        ImageIcon icon2 = null;
        URL ImageURL2 = getClass().getResource("/images/test.jpg");
        if(ImageURL2 != null)
        {
            Image img = new ImageIcon(ImageURL2).getImage();
            Image newImg = img.getScaledInstance(300,400 , Image.SCALE_SMOOTH);
            icon2 = new ImageIcon(newImg);
        }
        else
        {
            System.err.println("File " + "images/exit.png" + " not found");
        }
        JLabel label2 = new JLabel("Aleksej Ersov", icon2, JLabel.CENTER);
        label2.setHorizontalTextPosition(JLabel.CENTER);
        label2.setVerticalTextPosition(JLabel.BOTTOM);


        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(1,2));
        panel.add(label1);
        panel.add(label2);

        JOptionPane.showMessageDialog(null, panel, "About", JOptionPane.PLAIN_MESSAGE);
    }
}
