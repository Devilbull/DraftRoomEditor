package raf.draft.dsw.model.factory;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Building;

public class BuildingFactory extends DraftNodeFactory{
    @Override
    protected DraftNode createInstance(String name, DraftNodeComposite parent) {
        return new Building(name, parent);
    }

    @Override
    protected String getBaseName() {
        return "New Building";
    }

}
