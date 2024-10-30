package raf.draft.dsw.model.nodes;

import java.util.ArrayList;
import java.util.List;

public abstract class DraftNodeComposite extends DraftNode {

    private List<DraftNode> childDraftNodes = new ArrayList<DraftNode>();

    public DraftNodeComposite(String name, DraftNode parent) {
        super(name, parent);
        this.childDraftNodes = new ArrayList<>();
    }

    public DraftNodeComposite(String name, DraftNode parent, List<DraftNode> children) {
        super(name, parent);
        this.childDraftNodes = children;
    }

    public void addChild(DraftNode node) {
        childDraftNodes.add(node);
    }

    public void removeChild(DraftNode node) {
        childDraftNodes.remove(node);
    }
}
