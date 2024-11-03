package raf.draft.dsw.model.factory;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

public abstract class DraftNodeFactory {
    public abstract DraftNode createChild(DraftNodeComposite parent);
}
