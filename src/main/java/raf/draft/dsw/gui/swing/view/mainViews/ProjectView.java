package raf.draft.dsw.gui.swing.view.mainViews;

import lombok.Getter;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.sync.SyncEvent;
import raf.draft.dsw.observer.ISubscriber;
import raf.draft.dsw.state.StateManager;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class ProjectView extends JPanel implements ISubscriber<SyncEvent> {
    private TabbedPaneView tabbedPane;
    private HeadlineView headlineView;
    @Getter
    private final StateManager stateManager = new StateManager();

    public ProjectView() {
        tabbedPane = new TabbedPaneView(this);
        headlineView = new HeadlineView();
        tabbedPane.addChangeListener(e -> startSelectionState());
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(tabbedPane);
        add(headlineView);
    }

    public void setupView(Project project) {
        tabbedPane.loadProject(project);
        headlineView.setupHeadlineView(project.getName(),project.getAuthor());
//        tabbedPane.getSyncManager().addSubscriber(this);
        project.addSubscriber(this);
        revalidate();
    }

    public void totalClear() {
        tabbedPane.clear();
        headlineView.clear();
        revalidate();
    }

    //State starter methods
    public void startSelectionState(){
        stateManager.setSelectState();
    }
    public void startZoomState() { stateManager.setZoomState();}
    public void startAddState() {stateManager.setAddState();}
    public void startCopyPasteState() {stateManager.setCopyPasteState();}
    public void startDeleteState() {stateManager.setDeleteState();}
    public void startMoveState() {stateManager.setMoveState();}
    public void startEditState() {stateManager.setEditState();}
    public void startResizeState() {stateManager.setResizeState();}
    public void startRotateState() {stateManager.setRotateState();}
    public void startEditRoomState() {stateManager.setEditRoomState();}



    @Override
    public void update(SyncEvent projectEvent) {
        if (projectEvent.getEventType() == SyncEvent.EventType.RELOAD) {
            setupView(tabbedPane.getProject());
        } else if (projectEvent.getEventType() == SyncEvent.EventType.CLEAR) {
            totalClear();
        }


    }


}
