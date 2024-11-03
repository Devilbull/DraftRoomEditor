package raf.draft.dsw.model.factory;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Room;

public class BuildingFactory extends DraftNodeFactory{
    @Override
    public DraftNode createChild(DraftNodeComposite parent) {
        int i = 1;
        while (!parent.getChildDraftNodes().isEmpty()) {
            boolean found = false;

            for (DraftNode cn : parent.getChildDraftNodes()) {
                if (cn.getName().equals("New Building (" + i + ")")) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                return new Building("New Building (" + i + ")",parent);
            }

            i++;
        }

        return new Building("New Building", parent);
    }

}
