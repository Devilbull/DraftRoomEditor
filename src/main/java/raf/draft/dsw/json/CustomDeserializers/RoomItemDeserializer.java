package raf.draft.dsw.json.CustomDeserializers;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.items.RoomItem;

import java.awt.*;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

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

        DraftNodeComposite currentParent = (DraftNodeComposite) deserializationContext.getAttribute("currentParent");

        String className = node.get("type").asText();

        RoomItem newRoomItem = null;

        try {
            Class<?> roomItemClass = Class.forName(className);

//            newRoomItem = (RoomItem) roomItemClass.getDeclaredConstructor().newInstance();
//
//            newRoomItem.setName(node.get("room name").asText());
//            newRoomItem.setX(node.get("x").asInt());
//            newRoomItem.setY(node.get("y").asInt());
//
//            JsonNode dimensionsNode = node.get("dimensions");
//            if (dimensionsNode != null) {
//                Dimension dimensions = jsonParser.getCodec().treeToValue(dimensionsNode, Dimension.class);
//                newRoomItem.setDimensions(dimensions);
//            }
//
//            newRoomItem.setRotation(node.get("rotation").asInt());
//
            Constructor<?> constructor = roomItemClass.getDeclaredConstructor(
                    String.class,
                    DraftNode.class,
                    int.class,
                    int.class,
                    Dimension.class,
                    int.class
            );

            constructor.setAccessible(true);

            newRoomItem = (RoomItem) constructor.newInstance(
                    node.get("name").asText(),
                    (DraftNode) currentParent,
                    node.get("x").asInt(),
                    node.get("y").asInt(),
                    jsonParser.getCodec().treeToValue(node.get("dimensions"), Dimension.class),
                    node.get("rotation").asInt()
            );


        } catch (ClassNotFoundException e) {
            System.err.println("Error during deserialization: " + e.getMessage());
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            System.err.println("Error creating instance of RoomItem: " + e.getMessage());
        }

        return newRoomItem;
    }
}
