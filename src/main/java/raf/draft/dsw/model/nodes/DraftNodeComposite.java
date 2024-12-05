package raf.draft.dsw.model.nodes;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.structures.Project;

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

    public void rename(DraftNode draftNode, String[] newValues) {
        if (draftNode.getName().equals("")) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NAME_CANNOT_BE_EMPTY);
            return;
        }

        if (draftNode instanceof Project project) {
            if (newValues[1] != null && newValues[2] != null) {
                project.setAuthor(newValues[1]);
                project.setResource_path(newValues[2]);
            }
        }
        draftNode.setName(newValues[0]);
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
