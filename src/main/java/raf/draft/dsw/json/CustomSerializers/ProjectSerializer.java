package raf.draft.dsw.json.CustomSerializers;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Project;

import java.io.IOException;

public class ProjectSerializer extends StdSerializer<Project> {
    public ProjectSerializer() {
        this(null);
    }

    protected ProjectSerializer(Class<Project> t) {
        super(t);
    }

    @Override
    public void serialize(Project project, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.writeStartObject();

        jsonGenerator.writeStringField("project name", project.getName());
        jsonGenerator.writeStringField("author", project.getAuthor());
        jsonGenerator.writeStringField("path", project.getResource_path());
        jsonGenerator.writeStringField("type", "project");

        jsonGenerator.writeArrayFieldStart("children");
        for (DraftNode cn : project.getChildDraftNodes()) {
//            jsonGenerator.writeStringField("type", cn.getClass().getName());
            jsonGenerator.writeObject(cn);
        }
        jsonGenerator.writeEndArray();

        jsonGenerator.writeEndObject();
    }
}
