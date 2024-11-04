package raf.draft.dsw.model.factory;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Project;

public class ProjectFactory extends DraftNodeFactory{
    @Override
    protected DraftNode createInstance(String name, DraftNodeComposite parent) {
        return new Project(name, parent);
    }

    @Override
    protected String getBaseName() {
        return "New Project";
    }
}
