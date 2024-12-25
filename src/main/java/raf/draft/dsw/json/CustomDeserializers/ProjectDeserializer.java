package raf.draft.dsw.json.CustomDeserializers;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.nodes.DraftNodeComposite;
import raf.draft.dsw.model.structures.Building;
import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;

import java.io.IOException;

public class ProjectDeserializer extends StdDeserializer<Project> {
    public ProjectDeserializer() {
        this(null);
    }

    public ProjectDeserializer(Class<?> vc) {
        super(vc);
    }

    @Override
    public Project deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException, JacksonException {
        JsonNode node = jsonParser.getCodec().readTree(jsonParser);

        String name = node.get("project name").asText();
        String author = node.get("author").asText();
        String path = node.get("path").asText();

        DraftNodeComposite projectExplorer = ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer();
        Project newProject = new Project(name, projectExplorer);
        newProject.setAuthor(author);
        newProject.setResource_path(path);

        DraftTree tree = MainFrame.getInstance().getDraftTree();
        DraftTreeItem root = tree.getRoot();
        tree.addExistingChild(root, newProject);

//        DraftTreeItem project = tree.findDraftTreeItem(root, newProject);

        deserializationContext.setAttribute("currentParent", newProject);

        if (node.get("children").isArray()) {
            for (JsonNode element : node.get("children")) {
                if (element.get("type").asText().equals("building")) {

                    deserializationContext.readValue(element.traverse(jsonParser.getCodec()), Building.class);
//                    MainFrame.getInstance().getDraftTree().addExistingChild(project, deserializationContext.readValue(element.traverse(jsonParser.getCodec()), Building.class));

                } else if (element.get("type").asText().equals("room")) {

                    deserializationContext.readValue(element.traverse(jsonParser.getCodec()), Room.class);
//                    MainFrame.getInstance().getDraftTree().addExistingChild(project, deserializationContext.readValue(element.traverse(jsonParser.getCodec()), Room.class));

                }
            }
        }


        return newProject;
    }
}

