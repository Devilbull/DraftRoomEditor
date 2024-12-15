package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.Toilet;

import java.awt.*;
import java.awt.geom.Point2D;

public class ToiletPainter extends RoomElementPainter {
    private Toilet toilet;

    public ToiletPainter(Toilet toilet) {
        roomItem = toilet;
        this.toilet = toilet;
    }

    @Override
    public void paint(Graphics2D g, double scale,double oldScale) {

    }


    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        return false;
    }
}
