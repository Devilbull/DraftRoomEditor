package raf.draft.dsw.model;

import raf.draft.dsw.core.DraftRepository;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.ProjectExplorer;

public class DraftRepositoryImpl implements DraftRepository {
    private ProjectExplorer projectExplorer;

    public DraftRepositoryImpl() {
        projectExplorer = new ProjectExplorer("My Project Explorer");
    }

    @Override
    public ProjectExplorer getProjectExplorer() {
        return projectExplorer;
    }

    @Override
    public void addChild(DraftNodeComposite parent, DraftNode child) {

    }
}
