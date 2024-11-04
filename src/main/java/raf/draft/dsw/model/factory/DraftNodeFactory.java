package raf.draft.dsw.model.factory;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

public abstract class DraftNodeFactory {

    public DraftNode createChild(DraftNodeComposite parent) {
        int i = 1;
        while (!parent.getChildDraftNodes().isEmpty()) {
            boolean found = false;

            for (DraftNode cn : parent.getChildDraftNodes()) {
                if (cn.getName().equals(getBaseName() + " (" + i + ")")) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                return createInstance(getBaseName() + " (" + i + ")",parent);
            }

            i++;
        }

        return createInstance(getBaseName(), parent);
    }

    protected abstract DraftNode createInstance(String name, DraftNodeComposite parent);

    protected abstract String getBaseName();
}
