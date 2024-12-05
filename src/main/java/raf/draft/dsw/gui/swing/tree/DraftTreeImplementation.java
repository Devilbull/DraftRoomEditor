package raf.draft.dsw.gui.swing.tree;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.tree.view.DraftTreeView;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.factory.DraftFactoryUtil;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.gui.swing.tree.controller.TreeMouseListener;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.items.RoomItem;
import raf.draft.dsw.model.sync.SyncEvent;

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
    public void addChild(DraftTreeItem parent, RoomItem roomItem) {

        if (!(parent.getDraftNode() instanceof DraftNodeComposite parentNode)) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NODE_CANNOT_BE_ADDED);
            return;
        }

        DraftNode child;

        if (roomItem != null) {
            child = DraftFactoryUtil
                    .getDraftNodeFactory(parentNode, roomItem)
                    .createChild(parentNode);
        } else {
            child = DraftFactoryUtil
                    .getDraftNodeFactory(parentNode, null)
                    .createChild(parentNode);
        }

        DraftTreeItem draftTreeItem = new DraftTreeItem(child);
        parent.add(draftTreeItem);

        parentNode.addChild(child);

        /* synchronize the model */

        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD);

        synchronizeTheModel(syncEvent, parentNode, child);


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

        DraftNode draftNode = node.getDraftNode();

        if (parent instanceof DraftTreeItem parentItem) {

            DraftNodeComposite parentNode = (DraftNodeComposite) parentItem.getDraftNode();

            /* Removing from tree */
            parentItem.remove(node);

            /* Removing from model */
            parentNode.removeChild(node.getDraftNode());

            /* synchronize the model */

            SyncEvent syncEvent;
            if (draftNode instanceof Project) {
                syncEvent = new SyncEvent(SyncEvent.EventType.CLEAR);
            } else {
                syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD);
            }

            synchronizeTheModel(syncEvent, parentNode, draftNode);

            treeModel.reload(parentItem);
            SwingUtilities.updateComponentTreeUI(treeView);
        } else {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NODE_CANNOT_BE_DELETED);
        }
    }

    @Override
    public void renameNode(DraftTreeItem node, String[] newValues) {
        DraftNode draftNode = node.getDraftNode();

        if (draftNode instanceof Project project) {
            if (newValues[1] != null && newValues[2] != null) {
                project.setAuthor(newValues[1]);
                project.setResource_path(newValues[2]);
            }
        }
        draftNode.setName(newValues[0]);

        if (draftNode.getName().equals("")) {
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NAME_CANNOT_BE_EMPTY);
            return;
        }

        /* synchronize the model */
        SyncEvent syncEvent = new SyncEvent(SyncEvent.EventType.RELOAD);

        DraftNode parentNode = draftNode.getParent();

        synchronizeTheModel(syncEvent, parentNode, draftNode);

    }

    @Override
    public DraftTreeItem findDraftTreeItem(DraftTreeItem root, DraftNode draftNode) {
        // Проверяем текущий узел
        if (root.getDraftNode().equals(draftNode)) {
            return root;
        }

        // Рекурсивно обходим дочерние узлы
        for (int i = 0; i < root.getChildCount(); i++) {
            DraftTreeItem child = (DraftTreeItem) root.getChildAt(i);
            DraftTreeItem result = findDraftTreeItem(child, draftNode);
            if (result != null) {
                return result;
            }
        }

        // Если ничего не найдено, возвращаем null
        return null;
    }

    @Override
    public DraftTreeItem getRoot() {
        return (DraftTreeItem) treeModel.getRoot();
    }

    private void synchronizeTheModel(SyncEvent syncEvent, DraftNode parentNode, DraftNode childNode) {
        if (parentNode instanceof Project) {
            ((Project) parentNode).notifySubscribers(syncEvent);
        } else if (parentNode instanceof Building) {
            ((Project) parentNode.getParent()).notifySubscribers(syncEvent);
        } else if (parentNode instanceof Room) {
            ((Room) parentNode).notifySubscribers((Room) parentNode);
        } else if (parentNode instanceof ProjectExplorer) {
            ((Project) childNode).notifySubscribers(syncEvent);
        }
    }

}
