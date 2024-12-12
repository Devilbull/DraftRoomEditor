package raf.draft.dsw.model.structures.items;

import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.model.nodes.DraftNode;

import java.awt.*;
import java.util.Objects;

@Setter
public abstract class RoomItem extends DraftNode implements Prototype{
    //We need to add Location but will ask Dimitrije to make sure i do it right
    @Getter
    private int x, y;
    @Getter
    /* getDimensions() MUST BE USED EXTREMELY CAREFULLY because we are often making mistakes
    * calling getDimensions() instead of getPixelDimensions() */
    private Dimension dimensions;
    @Getter
    //goes from 0 to 3 clockwise
    private int rotation;
    @Getter
    @Setter
    private Color color = Color.BLACK;
    public RoomItem(String name, DraftNode parent,int x,int y, Dimension dimensions, int rotation) {
        super(name, parent);
        this.x = x;
        this.y = y;
        this.dimensions = dimensions;
        this.rotation = rotation;
    }

    public int cmToPixels(double cm) {
        final double DPI = Toolkit.getDefaultToolkit().getScreenResolution(); // Dots Per Inch (npr. 96 na standardnom ekranu)
        final double CM_TO_INCH = 0.393701; // 1 cm = 0.393701 inča
        return (int) (cm * CM_TO_INCH * DPI);
    }

    public double pixelsToCm(int pixels) {
        final double DPI = Toolkit.getDefaultToolkit().getScreenResolution(); // Dots Per Inch (напр., 96 на стандартном экране)
        final double INCH_TO_CM = 2.54; // 1 дюйм = 2.54 см
        return (pixels / DPI) * INCH_TO_CM;
    }

    public Dimension getPixelDimensions() {
        return new Dimension(
                cmToPixels(dimensions.width),
                cmToPixels(dimensions.height)
        );
    }

    public void setPixelDimension(Dimension dimension) {
        dimensions.width = (int) pixelsToCm(dimension.width);
        dimensions.height = (int) pixelsToCm(dimension.height);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RoomItem roomItem)) return false;
        if (!super.equals(o)) return false;
        return x == roomItem.x && y == roomItem.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), x, y);
    }

    public abstract Prototype clone();
}
