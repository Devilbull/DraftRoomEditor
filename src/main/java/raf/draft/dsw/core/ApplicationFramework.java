package raf.draft.dsw.core;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.command.CommandManager;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.logger.Logger;
import raf.draft.dsw.logger.LoggerFactory;
import raf.draft.dsw.message.generator.MessageGenerator;
import raf.draft.dsw.model.repository.DraftRoomRepository;

@Setter
@Getter
public class ApplicationFramework {
    //buduca polja za model celog projekta
    private static ApplicationFramework instance;
    public MessageGenerator messageGenerator;
    protected DraftRoomRepository draftRoomRepository;
    private CommandManager commandManager;

    public void run() {
        MainFrame mainFrame = MainFrame.getInstance();
        mainFrame.setVisible(true);

        if (messageGenerator != null) {
            messageGenerator.addSubscriber(mainFrame);
        }
    }

    private ApplicationFramework(){

    }

    public static ApplicationFramework getInstance(){
        if(instance == null){
            instance = new ApplicationFramework();
        }
        return instance;
    }

    public void initialize(DraftRoomRepository draftRoomRepository){

        MessageGenerator messageGenerator = new MessageGenerator();
        this.messageGenerator = messageGenerator;
        this.draftRoomRepository = draftRoomRepository;
        commandManager = new CommandManager();

        LoggerFactory loggerFactory = new LoggerFactory();
        Logger consoleLogger = loggerFactory.createLogger("CONSOLELOGGER");
        Logger fileLogger = loggerFactory.createLogger("FILELOGGER");

        messageGenerator.addSubscriber(consoleLogger);
        messageGenerator.addSubscriber(fileLogger);

    }
}
