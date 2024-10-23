package raf.draft.dsw.model.nodes;

import java.util.ArrayList;
import java.util.List;

public abstract class DraftNodeComposite extends DraftNode {

    private List<DraftNode> childDraftNodes = new ArrayList<DraftNode>();

    public void add(DraftNode node) {
        childDraftNodes.add(node);
    }

    public void remove(DraftNode node) {
        childDraftNodes.remove(node);
    }
}
