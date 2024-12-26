package raf.draft.dsw.json;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.databind.module.SimpleModule;
import raf.draft.dsw.json.CustomDeserializers.BuildingDeserializer;
import raf.draft.dsw.json.CustomDeserializers.ProjectDeserializer;
import raf.draft.dsw.json.CustomDeserializers.RoomDeserializer;
import raf.draft.dsw.json.CustomDeserializers.RoomItemDeserializer;
import raf.draft.dsw.json.CustomSerializers.BuildingSerializer;
import raf.draft.dsw.json.CustomSerializers.ProjectSerializer;
import raf.draft.dsw.json.CustomSerializers.RoomItemSerializer;
import raf.draft.dsw.json.CustomSerializers.RoomSerializer;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.items.RoomItem;

import java.io.File;
import java.io.IOException;

public class Json {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public Json() {
        SimpleModule module = new SimpleModule();

        module.addSerializer(Project.class, new ProjectSerializer());
        module.addSerializer(Building.class, new BuildingSerializer());
        module.addSerializer(Room.class, new RoomSerializer());
        module.addSerializer(RoomItem.class, new RoomItemSerializer());

        module.addDeserializer(Project.class, new ProjectDeserializer());
        module.addDeserializer(Building.class, new BuildingDeserializer());
        module.addDeserializer(Room.class, new RoomDeserializer());
        module.addDeserializer(RoomItem.class, new RoomItemDeserializer());

        objectMapper.registerModule(module);
    }

    // PROJECT TO JSON
    public void parseProjectToJson(File file, Project project) throws IOException {
        objectMapper.writeValue(file, project);
    }

    // JSON TO PROJECT
    public Project parseToProject(File file) throws IOException {
        return objectMapper.readValue(file, Project.class);
    }

    // ROOM TEMPLATE TO JSON
    public void parseRoomToTemplate(File file, Room room) throws IOException {
        objectMapper.writeValue(file, room);
    }

    // JSON TO ROOM TEMPLATE
    public Room parseToRoom(File file, DraftNode currentParent) throws IOException {
        ObjectReader reader = objectMapper.reader().withAttribute("currentParent", currentParent);
        return reader.readValue(file, Room.class);

    }
}
