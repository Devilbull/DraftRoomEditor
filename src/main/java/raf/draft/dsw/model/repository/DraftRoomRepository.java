package raf.draft.dsw.model.repository;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.ProjectExplorer;

public interface DraftRoomRepository {

    ProjectExplorer getProjectExplorer();
    /**
     * Here I truly do not understand why this method addChuld is using here.
     *
     * @author ershov
     * @date 1.11.24.
     */

    void addChild(DraftNodeComposite parent, DraftNode child);
}
