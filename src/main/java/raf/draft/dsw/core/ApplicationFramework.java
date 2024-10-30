package raf.draft.dsw.core;

import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.message.generator.MessageGenerator;

public class ApplicationFramework {
    //buduca polja za model celog projekta
    private static ApplicationFramework instance;
    public MessageGenerator messageGenerator;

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

        MainFrame mainFrame = MainFrame.getInstance();
        mainFrame.setVisible(true);

//        LoggerFactory loggerFactory = new LoggerFactory();
//        Logger consoleLogger = loggerFactory.createLogger("CONSOLELOGGER");
//        Logger fileLogger = loggerFactory.createLogger("FILELOGGER");

        messageGenerator.addSubscriber(mainFrame);

    }
}
