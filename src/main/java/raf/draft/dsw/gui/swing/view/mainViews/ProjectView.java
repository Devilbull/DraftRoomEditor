package raf.draft.dsw.gui.swing.view.mainViews;

import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.sync.SyncEvent;
import raf.draft.dsw.observer.ISubscriber;

import javax.swing.*;

public class ProjectView extends JPanel implements ISubscriber<SyncEvent> {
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
        tabbedPane.getSyncManager().addSubscriber(this);
        revalidate();
    }

    public void totalClear() {
        tabbedPane.clear();
        headlineView.clear();
        revalidate();
    }

    @Override
    public void update(SyncEvent projectEvent) {
        if (projectEvent.getEventType() == SyncEvent.EventType.RELOAD) {
            setupView(projectEvent.getProject());
        } else if (projectEvent.getEventType() == SyncEvent.EventType.CLEAR) {
            totalClear();
        }

    }
}
