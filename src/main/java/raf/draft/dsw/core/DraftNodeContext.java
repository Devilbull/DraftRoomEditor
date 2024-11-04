package raf.draft.dsw.core;

/**
 * This class is using for transfer values from one part of App to another.
 *
 * for example
 * buildingOrRoom: is value set in gui.swing.controller.AddNodeAction.java
 *                 get in model.factory.DraftFactoryUtil.java
 */

public class DraftNodeContext {
    private static DraftNodeContext instance = new DraftNodeContext();
    private boolean buildingOrRoom;

    private DraftNodeContext() {}

    public static DraftNodeContext getInstance() {
        return instance;
    }

    public boolean isRoom() {
        return buildingOrRoom;
    }

    public void setRoom(boolean isRoom) {
        this.buildingOrRoom = isRoom;
    }
}
