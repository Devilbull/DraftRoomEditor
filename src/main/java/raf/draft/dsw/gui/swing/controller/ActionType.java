package raf.draft.dsw.gui.swing.controller;

import javax.swing.*;

public enum ActionType {
    EXIT {
        @Override
        public Action createAction() {
            return new ExitAction();
        }
    },
    ABOUT_US {
        @Override
        public Action createAction() {
            return new AboutUsAction();
        }
    },
    NEW_PROJECT {
        @Override
        public Action createAction() {
            return new NewProjectAction();
        }
    };

    // Абстрактный метод для создания действий
    public abstract Action createAction();
}

