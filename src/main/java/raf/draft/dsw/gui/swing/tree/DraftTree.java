package raf.draft.dsw.gui.swing.tree;

import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.tree.view.DraftTreeView;
import raf.draft.dsw.model.structures.ProjectExplorer;

public interface DraftTree {

    DraftTreeView generateTree(ProjectExplorer projectExplorer);
    DraftTreeItem getSelectedNode();
    void addChild(DraftTreeItem parent);
    void removeNode(DraftTreeItem node);
    void renameNode(DraftTreeItem node);

}
