package raf.draft.dsw.model.structures;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

public class ProjectExplorer extends DraftNodeComposite {

    public ProjectExplorer(String name) {
        super(name, null);
    }

    @Override
    public void addChild(DraftNode child) {
        if (child != null &&  child instanceof Project){
            Project project = (Project) child;
            if (!this.getChildDraftNodes().contains(project)){
                this.getChildDraftNodes().add(project);
            }
        }
    }

    /**
     * Because TabbedPaneView.java realised completely by type Project (all methods requires object Project to do smth) so here we just get Project.
     * and don't implement Observer pattern for ProjectExplorer
     */
    @Override
    public <T> void reloadDraftNode(T draftNode) {
        if (draftNode instanceof raf.draft.dsw.model.structures.Project) {
            ProjectEvent projectEvent = new ProjectEvent(ProjectEvent.EventType.CLEAR, (raf.draft.dsw.model.structures.Project) draftNode);
            ((raf.draft.dsw.model.structures.Project) draftNode).reloadDraftNode(projectEvent);
        }
    }
}
