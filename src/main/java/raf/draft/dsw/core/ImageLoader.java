package raf.draft.dsw.core;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class ImageLoader {

    public static Icon loadIcon(String imagePath) {
        URL ImageURL = ImageLoader.class.getResource(imagePath);
        if(ImageURL != null) {
            try {
                Image img = new ImageIcon(ImageURL).getImage();
                Image newImg = img.getScaledInstance(300, 400, Image.SCALE_SMOOTH);
                return new ImageIcon(newImg);
            } catch (Exception e) {
                System.err.println("Image loading error" + e.getMessage());
            }
        } else {
            System.err.println("File " + imagePath + " not found");
        }

        return null;
    }

}
