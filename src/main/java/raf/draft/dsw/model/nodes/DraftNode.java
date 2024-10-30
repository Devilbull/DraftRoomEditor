package raf.draft.dsw.model.nodes;

import lombok.*;

@Getter
@Setter
public abstract class DraftNode {
    public String name;
    private DraftNode parent;

    public DraftNode(String name, DraftNode parent) {
        this.name = name;
        this.parent = parent;
    }
}
