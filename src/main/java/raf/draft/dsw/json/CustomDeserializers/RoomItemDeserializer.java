package raf.draft.dsw.json.CustomDeserializers;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import raf.draft.dsw.model.structures.items.Prototype;
import raf.draft.dsw.model.structures.items.RoomItem;

import java.io.IOException;

public class RoomItemDeserializer extends StdDeserializer<RoomItem> {

    public RoomItemDeserializer() {
        this(null);
    }

    protected RoomItemDeserializer(Class<?> vc) {
        super(vc);
    }

    @Override
    public RoomItem deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException, JacksonException {
        JsonNode node = jsonParser.getCodec().readTree(jsonParser);



        return null;
//        return newRoomItem;
    }
}
