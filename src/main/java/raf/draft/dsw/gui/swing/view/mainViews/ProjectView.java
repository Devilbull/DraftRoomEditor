package raf.draft.dsw.gui.swing.view.mainViews;

import raf.draft.dsw.message.generator.Message;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.observer.ISubscriber;

import javax.swing.*;

public class ProjectView extends JPanel implements ISubscriber<Project> {
    private TabbedPaneView tabbedPane;

    public ProjectView() {
        tabbedPane = new TabbedPaneView();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(tabbedPane);
    }

    public void setupView(Project project) {
        tabbedPane.loadProject(project);
        tabbedPane.getProject().addSubscriber(this);
        revalidate();
    }

    public void totalClear() {
        tabbedPane.clear();
        revalidate();
    }

    @Override
    public void update(Project project) {
        revalidate();
    }
}
