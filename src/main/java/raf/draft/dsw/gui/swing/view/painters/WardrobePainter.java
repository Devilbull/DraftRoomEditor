package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.Wardrobe;

import java.awt.*;
import java.awt.geom.Point2D;

public class WardrobePainter extends RoomElementPainter{
    private Wardrobe wardrobe;

    public WardrobePainter(Wardrobe wardrobe) {
        roomItem = wardrobe;
        this.wardrobe = wardrobe;
    }

    @Override
    public void paint(Graphics2D g, double scale) {

    }


    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        return false;
    }
}
