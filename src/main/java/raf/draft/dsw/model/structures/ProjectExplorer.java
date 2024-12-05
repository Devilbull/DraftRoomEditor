package raf.draft.dsw.model.structures;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.sync.SyncEvent;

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

            project.notifySubscribers(new SyncEvent(SyncEvent.EventType.RELOAD));
        }
    }
}
