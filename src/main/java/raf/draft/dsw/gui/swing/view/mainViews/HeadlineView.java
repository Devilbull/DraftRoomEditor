package raf.draft.dsw.gui.swing.view.mainViews;

import raf.draft.dsw.gui.swing.controller.ActionType;
import raf.draft.dsw.gui.swing.view.MainFrame;

import javax.swing.*;
import java.awt.*;

public class HeadlineView extends JPanel {
    private JLabel projectNameLabel = new JLabel("");
    private JLabel authorNameLabel =  new JLabel("");

    public HeadlineView() {
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));


        JPanel labelsPanel = new JPanel();
        labelsPanel.setLayout(new BoxLayout(labelsPanel, BoxLayout.Y_AXIS));
        projectNameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        authorNameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        labelsPanel.add(projectNameLabel);
        labelsPanel.add(authorNameLabel);
        labelsPanel.setAlignmentY(Component.CENTER_ALIGNMENT);


        JButton redoButton = new JButton();
        redoButton.setAction(MainFrame.getInstance().getActionManager().getAction(ActionType.REDO));
        redoButton.setAlignmentY(Component.CENTER_ALIGNMENT);


        JButton undoButton = new JButton();
        undoButton.setAction(MainFrame.getInstance().getActionManager().getAction(ActionType.UNDO));
        undoButton.setAlignmentY(Component.CENTER_ALIGNMENT);


        add(labelsPanel);
        add(Box.createHorizontalGlue());
        add(undoButton);
        add(Box.createRigidArea(new Dimension(10, 0)));
        add(redoButton);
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
