package raf.draft.dsw.model.structures;


import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

import java.awt.*;


public class Project extends DraftNodeComposite {
    public String name;
    @Setter
    @Getter
    public String author ="";
    @Setter
    @Getter
    public String resource_path = "/";


    public Project(String name, DraftNode parent) {
        super(name, parent);
    }

    @Override
    public void addChild(DraftNode node) {
        if(node instanceof Building || node instanceof Room){
            getChildDraftNodes().add(node);
        }
        else{
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NODE_CANNOT_BE_ADDED);
        }
    }

}
