package raf.draft.dsw.model.factory;

import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.ProjectExplorer;

public class DraftFactoryUtil {
    public static DraftNodeFactory getDraftNodeFactory(DraftNodeComposite parent) {
        if (parent instanceof ProjectExplorer)
            return new ProjectFactory();

        if (parent instanceof Project)
            if(MainFrame.getInstance().isBuldingOrRoom()){
                return new RoomFactory();
            }else
                return new BuildingFactory();

        if (parent instanceof Building)
            return new RoomFactory();



        return null;
    }
}
