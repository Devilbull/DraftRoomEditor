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
        // Check if the node is composite, meaning it can have child nodes
        if (node instanceof DraftNodeComposite) {
            DraftNodeComposite compositeNode = (DraftNodeComposite) node;

            // Create a copy of the child nodes list to avoid ConcurrentModificationException
            for (DraftNode child : new ArrayList<>(compositeNode.getChildDraftNodes())) {
                compositeNode.removeChild(child);  // Recursive call to delete child nodes
            }
        }

        // Remove the node itself from the parent's child list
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

    public abstract <T> void reloadDraftNode(T draftNode);

}
