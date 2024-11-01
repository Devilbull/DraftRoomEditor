package raf.draft.dsw.model.nodes;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter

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

    public abstract void addChild(DraftNode node);

    public void removeChild(DraftNode node) {
        childDraftNodes.remove(node);
    }

    public DraftNode getChildByName(String name) {
        for (DraftNode child: this.getChildDraftNodes()) {
            if (name.equals(child.getName())) {
                return child;
            }
        }
        return null;
    }
}
