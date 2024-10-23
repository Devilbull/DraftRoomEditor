package raf.draft.dsw.logger;

import raf.draft.dsw.logger.type.ConsoleLogger;
import raf.draft.dsw.logger.type.FileLogger;

public class LoggerFactory {

    public Logger createLogger(String loggerType){
        if (loggerType.toUpperCase().equals("CONSOLELOGGER"))
            return new ConsoleLogger();

        else  if (loggerType.toUpperCase().equals("FILELOGGER"))
            return new FileLogger();

        return null;
    }
}
