package raf.draft.dsw.gui.swing.tree;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.tree.view.DraftTreeView;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.factory.DraftFactoryUtil;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.ProjectExplorer;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;
import java.util.Random;

public class DraftTreeImplementation implements DraftTree {

    private DraftTreeView treeView;
    private DefaultTreeModel treeModel;

    @Override
    public DraftTreeView generateTree(ProjectExplorer projectExplorer) {

        DraftTreeItem root = new DraftTreeItem(projectExplorer);
        treeModel = new DefaultTreeModel(root);
        treeView = new DraftTreeView(treeModel);
        return treeView;
    }

    @Override
    public void addChild(DraftTreeItem parent) {

        if (!(parent.getDraftNode() instanceof DraftNodeComposite)) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NODE_CANNOT_BE_ADDED);
            return;
        }

        DraftNodeComposite parentNode = (DraftNodeComposite) parent.getDraftNode();
        DraftNode child = DraftFactoryUtil
                        .getDraftNodeFactory(parentNode)
                        .createChild(parentNode);

        DraftTreeItem draftTreeItem = new DraftTreeItem(child);
        parent.add(draftTreeItem);

        parentNode.addChild(child);

        treeView.expandPath(treeView.getSelectionPath());
        SwingUtilities.updateComponentTreeUI(treeView);
    }

    @Override
    public DraftTreeItem getSelectedNode() {
        return (DraftTreeItem) treeView.getLastSelectedPathComponent();
    }

    public void removeChild(DraftTreeItem child) {
            if(child.getParent() == null){
                ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NODE_CANNOT_BE_DELETED);
                return;
        }


    }
}
