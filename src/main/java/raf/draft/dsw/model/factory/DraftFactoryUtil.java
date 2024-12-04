package raf.draft.dsw.model.factory;

import raf.draft.dsw.core.DraftNodeContext;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.ProjectExplorer;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.items.RoomItem;

public class DraftFactoryUtil {
    public static DraftNodeFactory getDraftNodeFactory(DraftNodeComposite parent, RoomItem roomItem) {

        if (parent instanceof ProjectExplorer)
            return new ProjectFactory();

        if (parent instanceof Project)
            if(DraftNodeContext.getInstance().isRoom()){
                return new RoomFactory();
            }else
                return new BuildingFactory();

        if (parent instanceof Building)
            return new RoomFactory();

        if (parent instanceof Room)
            return new RoomItemFactory(roomItem);

        return null;
    }
}
