package raf.draft.dsw.model.nodes;

import lombok.*;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.structures.Project;

import java.util.Objects;

@Getter
@Setter
public abstract class DraftNode {
    public String name;
    @ToString.Exclude
    private DraftNode parent;

    public DraftNode(String name, DraftNode parent) {
        this.name = name;
        this.parent = parent;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DraftNode draftNode = (DraftNode) o;
        return Objects.equals(name, draftNode.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

}
