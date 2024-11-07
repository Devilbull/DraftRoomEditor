package raf.draft.dsw.gui.swing.view.mainViews;

import javax.swing.*;
import java.awt.*;

public class HeadlineView extends JPanel {
    private JLabel projectNameLabel = new JLabel("");
    private JLabel authorNameLabel =  new JLabel("");

    public HeadlineView() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        projectNameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        authorNameLabel.setAlignmentX(LEFT_ALIGNMENT);
        add(projectNameLabel);
        add(authorNameLabel);
    }

    public void setupHeadlineView(String projectName, String author) {
        this.projectNameLabel.setText("Project Name: "+projectName);
        this.authorNameLabel.setText("Author: " +  author);
        repaint();
    }

    public void setProjectNameLabel(String projectName){
        this.projectNameLabel.setText("Project Name: "+projectName);
        repaint();
    }

    public void setAuthorNameLabel(String author){
        this.authorNameLabel.setText("Author: "+author);
        repaint();
    }


    public void clear() {
        authorNameLabel.setText("");
        projectNameLabel.setText("");
        repaint();
    }
}
