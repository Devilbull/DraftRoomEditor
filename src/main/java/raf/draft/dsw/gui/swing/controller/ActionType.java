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
    ADD_NODE {
        @Override
        public Action createAction() {
            return new AddNodeAction();
        }
    },
    DELETE_NODE{
        @Override
        public Action createAction() {
            return new DeleteNodeAction();
        }
    },
    CHANGE_NODE{
        @Override
        public Action createAction() {
            return new ChangeNodeAction();
        }
    };

    // Абстрактный метод для создания действий
    public abstract Action createAction();
}

