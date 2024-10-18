package raf.draft.dsw.gui.swing.controller;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class ActionManager {
    private final Map<ActionType, Action> actions = new HashMap<>();

    public ActionManager() {
        // Инициализируем действия
        for (ActionType type : ActionType.values()) {
            actions.put(type, type.createAction());
        }
    }

    public Action getAction(ActionType type) {
        return actions.get(type);
    }
}
