package raf.draft.dsw.json.CustomDeserializers;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.items.RoomItem;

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

        System.out.println("currentParent: " + currentParent);

        Room newRoom = new Room(name, currentParent);
        newRoom.setWidth(node.get("width").asInt());
        newRoom.setHeight(node.get("height").asInt());

        DraftTree tree = MainFrame.getInstance().getDraftTree();
        DraftTreeItem root = tree.getRoot();
        tree.addExistingChild(tree.findDraftTreeItem(root, currentParent), newRoom);
        DraftTreeItem roomDraftTree = tree.findDraftTreeItem(root, newRoom);

        deserializationContext.setAttribute("currentParent", newRoom);

        if (node.get("room elements").isArray()) {
            for (JsonNode element : node.get("room elements")) {

                // just save element in tree
                DraftNode child = deserializationContext.readValue(element.traverse(jsonParser.getCodec()), RoomItem.class);
                MainFrame.getInstance().getDraftTree().addExistingChild(roomDraftTree, child);

            }
        }

        deserializationContext.setAttribute("currentParent", currentParent);

        return newRoom;
    }
}
