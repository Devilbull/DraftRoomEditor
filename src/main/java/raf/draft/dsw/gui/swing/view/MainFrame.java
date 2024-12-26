package raf.draft.dsw.gui.swing.view;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.controller.ActionManager;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.DraftTreeImplementation;
import raf.draft.dsw.gui.swing.view.mainViews.ProjectView;
import raf.draft.dsw.message.MessageType;
import raf.draft.dsw.message.generator.Message;
import raf.draft.dsw.observer.ISubscriber;

import javax.swing.JOptionPane;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.nio.file.Paths;

@Getter
@Setter
public class MainFrame extends JFrame implements ISubscriber<Message> {
    //buduca polja za sve komponente view-a na glavnom prozoru
    private static MainFrame instance;

    private ActionManager actionManager;
    private JMenuBar menu;
    private JToolBar toolBar;
    private DraftTree draftTree;

    private JToolBar toolBar2;

    private ProjectView desktop;

    private JFileChooser fileChooser;

    private MainFrame(){

        actionManager = new ActionManager();
        draftTree = new DraftTreeImplementation();
//        syncManager = new SyncManager();

    }

    public static MainFrame getInstance(){
        if(instance == null){
            instance = new MainFrame();
            instance.initialize();
        }
        return instance;
    }


    @Override
    public void update(Message message) {
        int messageType = switch (message.getType()) {
            case MessageType.INFORMATION -> JOptionPane.INFORMATION_MESSAGE;
            case MessageType.WARNING -> JOptionPane.WARNING_MESSAGE;
            case MessageType.ERROR -> JOptionPane.ERROR_MESSAGE;
            default -> throw new IllegalStateException("Unexpected value: " + message.getType());
        };

        JOptionPane.showMessageDialog(this, message.getMessage(), String.valueOf(message.getType()), messageType);
    }

    private void initialize(){
        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screenSize = kit.getScreenSize();
        int screenHeight = screenSize.height;
        int screenWidth = screenSize.width;
        setSize(screenWidth / 2, screenHeight / 2);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("DraftRoom Application");

        menu = new MyMenuBar();
        setJMenuBar(menu);

        toolBar = new MyToolBar();
        add(toolBar, BorderLayout.NORTH);

        toolBar2 = new RoomToolBar();
        add(toolBar2, BorderLayout.EAST);


        JTree projectExplorer = draftTree.generateTree(ApplicationFramework.getInstance().getDraftRoomRepository().getProjectExplorer());


        desktop = new ProjectView();

        JScrollPane scroll=new JScrollPane(projectExplorer);
        scroll.setMinimumSize(new Dimension(200,150));
        JSplitPane split=new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,scroll,desktop);

        getContentPane().add(split,BorderLayout.CENTER);
        split.setDividerLocation(250);
        split.setOneTouchExpandable(true);

    }

    public File displayFileChooser(String type) {
        fileChooser = new JFileChooser();
        if (type.equals("save"))
            fileChooser.showSaveDialog(this);
        else if (type.equals("open template")) {
//            fileChooser.setCurrentDirectory(new File(String.valueOf(Paths.get("src\\main\\resources\\templates").toAbsolutePath())));
            fileChooser.setCurrentDirectory(Paths.get("src/main/resources/templates").toAbsolutePath().toFile());
            fileChooser.showOpenDialog(this);
        } else
            fileChooser.showOpenDialog(this);
        return fileChooser.getSelectedFile();
    }
}
