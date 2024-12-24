package raf.draft.dsw.gui.swing.tree;

import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.tree.view.DraftTreeView;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.model.structures.items.RoomItem;

import java.awt.*;

public interface DraftTree {

    DraftTreeView generateTree(ProjectExplorer projectExplorer);
    DraftTreeItem getSelectedNode();
    void addChild(DraftTreeItem parent, RoomItem roomItem);
    void addExistingChild(DraftTreeItem parent, DraftNode child);
    void removeNode(DraftTreeItem node);
    void renameNode(DraftTreeItem node, String[] newValues);
    DraftTreeItem findDraftTreeItem(DraftTreeItem tree, DraftNode node);
    DraftTreeItem getRoot();
    Component getDraftTreeView();

}
