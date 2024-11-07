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
import raf.draft.dsw.gui.swing.tree.controller.TreeMouseListener;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeNode;

public class DraftTreeImplementation implements DraftTree {

    private DraftTreeView treeView;
    private DefaultTreeModel treeModel;

    @Override
    public DraftTreeView generateTree(ProjectExplorer projectExplorer) {

        DraftTreeItem root = new DraftTreeItem(projectExplorer);
        treeModel = new DefaultTreeModel(root);
        treeView = new DraftTreeView(treeModel);

        treeView.addMouseListener(new TreeMouseListener(treeView));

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

        /* Reload component in model */
        parentNode.reloadDraftNode(parentNode);

        treeView.expandPath(treeView.getSelectionPath());
        SwingUtilities.updateComponentTreeUI(treeView);
    }

    @Override
    public DraftTreeItem getSelectedNode() {
        return (DraftTreeItem) treeView.getLastSelectedPathComponent();
    }

    @Override
    public void removeNode(DraftTreeItem node) {
        TreeNode parent = node.getParent();

        if (parent == null) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NODE_CANNOT_BE_DELETED);
            return;
        }

        if (parent instanceof DraftTreeItem) {
            /* Removing from tree */
            DraftTreeItem parentItem = (DraftTreeItem) parent;
            parentItem.remove(node);

            /* Removing from model */
            DraftNodeComposite parentNode = (DraftNodeComposite) parentItem.getDraftNode();
            parentNode.removeChild(node.getDraftNode());

            /* Reload component in model */
            /**
             * If suddenly the object being deleted is the Project itself, then we pass it to ProjectExplorer
             */
            if (node.getDraftNode() instanceof Project) {
                parentNode.reloadDraftNode(node.getDraftNode());
            } else {
                parentNode.reloadDraftNode(parentNode);
            }

            treeModel.reload(parentItem);
            SwingUtilities.updateComponentTreeUI(treeView);
        } else {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NODE_CANNOT_BE_DELETED);
        }
    }

    @Override
    public void renameNode(DraftTreeItem node) {
        node.setName(""); // inside "" some new name from Action in controller

        // here reload tree if necessary
    }
}
