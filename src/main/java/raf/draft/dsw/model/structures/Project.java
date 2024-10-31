package raf.draft.dsw.model.structures;

import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;

public class Project extends DraftNodeComposite {
    public String name;
    public String author;
    public String resource_path;


    public Project(String name, DraftNode parent) {
        super(name, parent);
    }
}
