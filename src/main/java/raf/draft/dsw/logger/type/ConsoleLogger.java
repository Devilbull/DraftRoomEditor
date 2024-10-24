package raf.draft.dsw.logger.type;

import raf.draft.dsw.logger.Logger;
import raf.draft.dsw.message.generator.Message;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ConsoleLogger implements Logger {

    //[ERROR][12.11.2024. 22:56] ProjectExplorer ne može biti obrisan.
    @Override
    public void runLog(Message msg) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyy HH:mm:ss");
        String date = sdf.format(new Date());

        System.out.println("["+msg.getType()+"]" + "["+date+"] "+ msg.getMessage());

    }

    @Override
    public void update(Object object, Enum e) {
            runLog((Message) object);
    }
}
