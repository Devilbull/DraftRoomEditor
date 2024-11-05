package raf.draft.dsw.gui.swing.view.mainViews;

import raf.draft.dsw.model.structures.Project;

import javax.swing.*;

public class ProjectView extends JPanel {
    private TabbedPaneView tabbedPane;

    public ProjectView() {
        tabbedPane = new TabbedPaneView();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(tabbedPane);
    }

    public void setupView(Project project) {
        tabbedPane.loadProject(project);
        revalidate();
    }

    public void totalClear() {
        tabbedPane.clear();
        revalidate();
    }

}
