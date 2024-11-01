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
    NEW_PROJECT_ACTION {
        @Override
        public Action createAction() {
            return new NewProjectAction();
        }
    };

    // Abstract method to create actions
    public abstract Action createAction();
}

