package raf.draft.dsw.json.CustomSerializers;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import raf.draft.dsw.model.structures.items.RoomItem;

import java.io.IOException;

public class RoomItemSerializer extends StdSerializer<RoomItem> {
    public RoomItemSerializer() {
        this(null);
    }

    protected RoomItemSerializer(Class<RoomItem> t) {
        super(t);
    }

    @Override
    public void serialize(RoomItem roomItem, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.writeStartObject();

        jsonGenerator.writeStringField("type", roomItem.getClass().getSimpleName());

        jsonGenerator.writeStringField("name", roomItem.getName());
        jsonGenerator.writeNumberField("x", roomItem.getX());
        jsonGenerator.writeNumberField("y", roomItem.getX());
        jsonGenerator.writeObjectField("dimensions", roomItem.getDimensions());
        jsonGenerator.writeNumberField("rotation",roomItem.getRotation());

        jsonGenerator.writeEndObject();
    }
}

