package raf.draft.dsw.model.structures;


import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.sync.SyncEvent;
import raf.draft.dsw.observer.IPublisher;
import raf.draft.dsw.observer.ISubscriber;

import java.util.ArrayList;


public class Project extends DraftNodeComposite{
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
        if(node instanceof Building){
            getChildDraftNodes().add(node);
        } else if(node instanceof Room){
            getChildDraftNodes().add(node);
        }
        else{
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NODE_CANNOT_BE_ADDED);
        }
    }

    @Override
    public <Project> raf.draft.dsw.model.structures.Project getProjectNode(Project node) {
        return (raf.draft.dsw.model.structures.Project) node;
    }


}
