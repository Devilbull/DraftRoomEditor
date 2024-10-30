package raf.draft.dsw.logger.type;

import raf.draft.dsw.logger.Logger;
import raf.draft.dsw.message.generator.Message;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FileLogger implements Logger {
    private static final String filePath = "DSWProjekat/src/main/resources/log.txt";

    @Override
    public void update(Message message) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyy HH:mm:ss");
        String date = sdf.format(new Date());
        String logMsg = "["+message.getType()+"]" + "["+date+"] "+ message.getMessage();

        BufferedWriter bw = null;
        try{
            bw = new BufferedWriter(new FileWriter(filePath, true));
            bw.write(logMsg);
            bw.newLine();

        }catch (IOException e) {
            System.err.println("Error writing to the file: " + e.getMessage());
        }
    }

}
