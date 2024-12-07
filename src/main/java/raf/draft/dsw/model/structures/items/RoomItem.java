package raf.draft.dsw.model.structures.items;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.nodes.DraftNode;

import java.awt.*;
@Getter
@Setter
public abstract class RoomItem extends DraftNode implements Prototype{
    //We need to add Location but will ask Dimitrije to make sure i do it right
    private int x, y;
    private Dimension dimensions;
    //goes from 0 to 3 clockwise
    private int rotation;
    public RoomItem(String name, DraftNode parent,int x,int y, Dimension dimensions, int rotation) {
        super(name, parent);
        this.x = x;
        this.y = y;
        this.dimensions = toPixelDimensions(dimensions);
        this.rotation = rotation;
    }

    public int cmToPixels(double cm) {
//        final double DPI = Toolkit.getDefaultToolkit().getScreenResolution(); // Dots Per Inch (npr. 96 na standardnom ekranu)
//        final double CM_TO_INCH = 0.393701; // 1 cm = 0.393701 inča
//        return (int) (cm * CM_TO_INCH * DPI);
        final double PIXELS_PER_CM = 7; // 10 пикселей на 1 см
        return (int) (cm * PIXELS_PER_CM);
    }

    public Dimension toPixelDimensions(Dimension dimension) {
        return new Dimension(
                cmToPixels(dimension.getWidth()),
                cmToPixels(dimension.getHeight())
        );
    }

    public abstract Prototype clone();
}
