package raf.draft.dsw.json.CustomDeserializers;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Room;

import java.io.IOException;

public class RoomDeserializer extends StdDeserializer<Room> {
    public RoomDeserializer() {
        this(null);
    }

    protected RoomDeserializer(Class<?> vc) {
        super(vc);
    }

    @Override
    public Room deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException, JacksonException {
        JsonNode node = jsonParser.getCodec().readTree(jsonParser);
        String name = node.get("room name").asText();

        DraftNodeComposite currentParent = (DraftNodeComposite) deserializationContext.getAttribute("currentParent");

        Room newRoom = new Room(name, currentParent);

        deserializationContext.setAttribute("currentParent", newRoom);

//        if (node.get("room elements").isArray()) {
//            for (JsonNode element : node.get("room elements")) {
//                if (element.get("general type").asText().equals("interclass"))
//                    newRoom.loadChild(deserializationContext.readValue(element.traverse(jsonParser.getCodec()), InterClass.class));
//                else
//                    newRoom.loadChild(deserializationContext.readValue(element.traverse(jsonParser.getCodec()), Connection.class));
//            }
//        }

        deserializationContext.setAttribute("currentParent", currentParent);

        return newRoom;
    }
}
