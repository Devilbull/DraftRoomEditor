package raf.draft.dsw.json.CustomDeserializers;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Room;

import java.io.IOException;

public class BuildingDeserializer extends StdDeserializer<Building> {
    public BuildingDeserializer() {
        this(null);
    }

    protected BuildingDeserializer(Class<?> vc) {
        super(vc);
    }

    @Override
    public Building deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException, JacksonException {
        JsonNode node = jsonParser.getCodec().readTree(jsonParser);
        String name = node.get("building name").asText();

        DraftNodeComposite currentParent = (DraftNodeComposite) deserializationContext.getAttribute("currentParent");

        Building newBuilding = new Building(name, currentParent);

        DraftTree tree = MainFrame.getInstance().getDraftTree();
        DraftTreeItem root = tree.getRoot();

        tree.addExistingChild(tree.findDraftTreeItem(root, currentParent), newBuilding);

//        DraftTreeItem building = tree.findDraftTreeItem(root, newBuilding);

        deserializationContext.setAttribute("currentParent", newBuilding);

        if (node.get("building elements").isArray()) {
            for (JsonNode element : node.get("building elements")) {

                deserializationContext.readValue(element.traverse(jsonParser.getCodec()), Room.class);
//                MainFrame.getInstance().getDraftTree().addExistingChild(building, deserializationContext.readValue(element.traverse(jsonParser.getCodec()), Room.class));

            }
        }

        deserializationContext.setAttribute("currentParent", currentParent);

        return newBuilding;
    }
}
