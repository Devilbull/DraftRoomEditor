package raf.draft.dsw.core;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.message.generator.MessageGenerator;
import raf.draft.dsw.model.DraftRepositoryImpl;
@Getter
@Setter
public class ApplicationFramework {
    //buduca polja za model celog projekta
    private static ApplicationFramework instance;
    protected MessageGenerator messageGenerator;
    protected DraftRepository repository;



    private ApplicationFramework(){
        initialize();
    }

    public static ApplicationFramework getInstance(){
        if(instance == null){
            instance = new ApplicationFramework();
        }
        return instance;
    }

    public void initialize(){

        MessageGenerator messageGenerator = new MessageGenerator();
        this.messageGenerator = messageGenerator;
        repository = new DraftRepositoryImpl();
        MainFrame mainFrame = MainFrame.getInstance();
        mainFrame.setVisible(true);

//        LoggerFactory loggerFactory = new LoggerFactory();
//        Logger consoleLogger = loggerFactory.createLogger("CONSOLELOGGER");
//        Logger fileLogger = loggerFactory.createLogger("FILELOGGER");

        messageGenerator.addSubscriber(mainFrame);

    }
}
