package raf.draft.dsw.core;

import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

public class NodeUtils {

    // We need to make sure we can't name two projects with the same name
    public static boolean nameExists(DraftNode node, String newName) {
        DraftNode parent = node.getParent();
        if (!(parent instanceof DraftNodeComposite composite)) {
            return false;
        }

        for (DraftNode child : composite.getChildDraftNodes()) {
            if (child.getName().equals(newName) && node != child) {
                return true;
            }
        }
        return false;
    }

    public static void showError(ErrorType errorType) {
        ApplicationFramework.getInstance().getMessageGenerator().generateMessage(errorType);
    }

}
