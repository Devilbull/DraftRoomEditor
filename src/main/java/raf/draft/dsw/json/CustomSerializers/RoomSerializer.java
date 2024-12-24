package raf.draft.dsw.json.CustomSerializers;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;

import java.io.IOException;

public class RoomSerializer extends StdSerializer<Room> {
    public RoomSerializer() {
        this(null);
    }

    protected RoomSerializer(Class<Room> t) {
        super(t);
    }

    @Override
    public void serialize(Room room, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.writeStartObject();

        jsonGenerator.writeStringField("room name", room.getName());
        jsonGenerator.writeStringField("type", "room");
        jsonGenerator.writeNumberField("width", room.getWidth());
        jsonGenerator.writeNumberField("height", room.getHeight());
        jsonGenerator.writeArrayFieldStart("room elements");
        for (DraftNode cn : room.getChildDraftNodes())
            jsonGenerator.writeObject(cn);
        jsonGenerator.writeEndArray();

        jsonGenerator.writeEndObject();
    }
}
