package raf.draft.dsw.gui.swing.controller;

import raf.draft.dsw.gui.swing.controller.commandAction.RedoAction;
import raf.draft.dsw.gui.swing.controller.commandAction.UndoAction;
import raf.draft.dsw.gui.swing.controller.serializerAction.*;
import raf.draft.dsw.gui.swing.controller.stateAction.*;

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
    },
    SELECT_ELEMENT{
        @Override
        public Action createAction() {
            return new SelectionStateAction();
        }
    },
    MOVE_ELEMENT{
        @Override
        public Action createAction() {
            return new MoveStateAction();
        }
    },
    ADD_ELEMENT{
        @Override
        public Action createAction() {
            return new AddStateAction();
        }
    },
    DELETE_ELEMENT{
        @Override
        public Action createAction() {
            return new DeleteStateAction();
        }
    },
    ROTATE_ELEMENT{
        @Override
        public Action createAction() {
            return new RotateStateAction();
        }
    },
    RESIZE_ELEMENT{
        @Override
        public Action createAction() {
            return new ResizeStateAction();
        }
    },
    COPY_ELEMENT{
        @Override
        public Action createAction() {
            return new CopyStateAction();
        }
    },
    PASTE_ELEMENT{
        @Override
        public Action createAction() {
            return new PasteStateAction();
        }
    },
    EDIT_ROOM{
        @Override
        public Action createAction() {
            return new EditRoomStateAction();
        }
    },
    EDIT_ELEMENT{
        @Override
        public Action createAction() {
            return new EditElementStateAction();
        }
    },
    ZOOM{
        @Override
        public Action createAction() {
            return new ZoomStateAction();
        }
    },
    REDO{
        @Override
        public Action createAction() {
            return new RedoAction();
        }
    },
    UNDO{
        @Override
        public Action createAction() {
            return new UndoAction();
        }
    },
    SAVE{
        @Override
        public Action createAction() { return new SaveProjectAction(); }
    },
    SAVE_AS{
        @Override
        public Action createAction() { return new SaveAsProjectAction(); }
    },
    LOAD{
        @Override
        public Action createAction() { return new LoadProjectAction(); }
    },
    SAVE_TEMPLATE{
        @Override
        public Action createAction() { return new SaveTemplateAction(); }
    },
    LOAD_TEMPLATE{
        @Override
        public Action createAction() { return new LoadTemplateAction(); }
    },
    ORGANIZE_ROOM{
        @Override
        public Action createAction() { return new OrganizeRoomAction(); }
    };

    public abstract Action createAction();
}

