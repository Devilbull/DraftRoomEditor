package raf.draft.dsw.json.CustomSerializers;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;

import java.io.IOException;

public class BuildingSerializer extends StdSerializer<Building> {
    public BuildingSerializer() {
        this(null);
    }

    protected BuildingSerializer(Class<Building> t) {
        super(t);
    }

    @Override
    public void serialize(Building building, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.writeStartObject();

        jsonGenerator.writeStringField("building name", building.getName());
        jsonGenerator.writeStringField("type", "building");
        jsonGenerator.writeArrayFieldStart("building elements");
        for (DraftNode cn : building.getChildDraftNodes())
            jsonGenerator.writeObject(cn);
        jsonGenerator.writeEndArray();

        jsonGenerator.writeEndObject();
    }
}
