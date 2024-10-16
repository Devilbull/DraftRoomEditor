package raf.draft.dsw.gui.swing.controller;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public abstract class AbstractRoomAction extends AbstractAction {

    public Icon loadIcon(String fileName, int width, int height){

        URL ImageURL = getClass().getResource(fileName);
        if(ImageURL != null) {
            try {
                Image img = new ImageIcon(ImageURL).getImage();
                Image newImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
                return new ImageIcon(newImg);
            } catch (Exception e) {
                System.err.println("Image loading error" + e.getMessage());
            }
        } else {
            System.err.println("File " + fileName + " not found");
        }
        return null;
    }
}
