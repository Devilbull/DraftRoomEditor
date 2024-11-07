package raf.draft.dsw.gui.swing.view.mainViews;

import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.ProjectEvent;
import raf.draft.dsw.observer.ISubscriber;

import javax.swing.*;

public class ProjectView extends JPanel implements ISubscriber<ProjectEvent> {
    private TabbedPaneView tabbedPane;
    private HeadlineView headlineView;

    public ProjectView() {
        tabbedPane = new TabbedPaneView();
        headlineView = new HeadlineView();
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(tabbedPane);
        add(headlineView);
    }

    public void setupView(Project project) {
        tabbedPane.loadProject(project);
        headlineView.setupHeadlineView(project.getName(),project.getAuthor());
        tabbedPane.getProject().addSubscriber(this);
        revalidate();
    }

    public void totalClear() {
        tabbedPane.clear();
        headlineView.clear();
        revalidate();
    }

    @Override
    public void update(ProjectEvent projectEvent) {
        if (projectEvent.getEventType() == ProjectEvent.EventType.UPDATE) {
            setupView(projectEvent.getProject());
        } else if (projectEvent.getEventType() == ProjectEvent.EventType.CLEAR) {
            totalClear();
        }

    }
}
