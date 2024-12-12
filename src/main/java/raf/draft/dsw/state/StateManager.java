package raf.draft.dsw.state;

import lombok.Getter;
import raf.draft.dsw.state.states.*;

@Getter
public class StateManager {
    private State currentState;
    //Add State,Edit Room State,Select State,Resize State,Rotate State,
    // Copy and Paste States,Move State,Zoom State,Edit State,Delete state
    private final AddState addState = new AddState();
    private final CopyState copyState = new CopyState();
    private final PasteState pasteState = new PasteState();
    private final MoveState moveState = new MoveState();
    private final DeleteState deleteState = new DeleteState();
    private final EditState editState = new EditState();
    private final EditRoomState editRoomState = new EditRoomState();
    private final ResizeState resizeState = new ResizeState();
    private final SelectState selectState = new SelectState();
    private final RotateState rotateState = new RotateState();
    private final ZoomState zoomState = new ZoomState();

    public void setAddState(){
        currentState = addState;
    }
    public void setCopyState(){
        currentState = copyState;
    }
    public void setPasteState(){currentState = pasteState;}
    public void setMoveState(){
        currentState = moveState;
    }
    public void setDeleteState(){
        currentState = deleteState;
    }
    public void setEditState(){
        currentState = editState;
    }
    public void setEditRoomState(){
        currentState = editRoomState;
    }
    public void setResizeState(){
        currentState = resizeState;
    }
    public void setSelectState(){
        currentState = selectState;
    }
    public void setRotateState(){
        currentState = rotateState;
    }
    public void setZoomState(){
        currentState = zoomState;
    }

}
