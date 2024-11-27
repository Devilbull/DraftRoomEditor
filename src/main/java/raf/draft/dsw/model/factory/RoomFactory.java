package raf.draft.dsw.model.factory;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Room;

import javax.swing.*;
import java.awt.*;

public class RoomFactory extends DraftNodeFactory{
    @Override
    protected DraftNode createInstance(String name, DraftNodeComposite parent) {

        return new Room(name, parent);
    }

    @Override
    protected String getBaseName() {
        return "New Room";
    }


}
