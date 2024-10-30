package raf.draft.dsw.gui.swing.tree.model;

import raf.draft.dsw.model.nodes.DraftNode;
import lombok.*;

import javax.swing.tree.DefaultMutableTreeNode;

@Getter
@Setter
public class DraftTreeItem extends DefaultMutableTreeNode {

    private DraftNode draftNode;

    public DraftTreeItem(DraftNode draft) {
        this.draftNode = draft;
    }

    @Override
    public String toString() {
        return draftNode.getName();
    }

    public void setName(String name) {
        this.draftNode.setName(name);
    }
}
