package raf.draft.dsw.model.structures;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.sync.SyncEvent;

public class Building extends DraftNodeComposite {
    public Building(String name, DraftNode parent) {
        super(name, parent);
    }

    @Override
    public void addChild(DraftNode node) {
        if(node instanceof Room){
            getChildDraftNodes().add(node);
        }
        else{
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NODE_CANNOT_BE_ADDED);
        }
    }

    /**
     * Because TabbedPaneView.java realised completely by type Project (all methods requires object Project to do smth) so here we just get Project.
     * and don't implement Observer pattern for Building
     */
    @Override
    public <Building> Project getProjectNode(Building node) {
        if (node instanceof DraftNode) {
            Project projectNode = (Project)((DraftNode) node).getParent();
            return projectNode;
        }
        return null;
    }
}
