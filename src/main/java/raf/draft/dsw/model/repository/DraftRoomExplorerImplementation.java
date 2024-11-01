package raf.draft.dsw.model.repository;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.ProjectExplorer;

public class DraftRoomExplorerImplementation implements DraftRoomRepository {

    private ProjectExplorer projectExplorer;

    public DraftRoomExplorerImplementation() {
        projectExplorer = new ProjectExplorer("New Project Explorer, just take and use it");
    }

    @Override
    public ProjectExplorer getProjectExplorer() {
        return projectExplorer;
    }

    @Override
    public void addChild(DraftNodeComposite parent, DraftNode child) {
        // What should be here??
    }


}
