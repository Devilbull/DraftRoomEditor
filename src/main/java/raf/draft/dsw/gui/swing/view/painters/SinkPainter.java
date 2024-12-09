package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.Sink;

import java.awt.*;
import java.awt.geom.Point2D;

public class SinkPainter extends RoomElementPainter{
    private Sink sink;

    public SinkPainter(Sink sink) {
        roomItem = sink;
        this.sink = sink;
    }

    @Override
    public void paint(Graphics2D g, double scale) {

    }


    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        return false;
    }
}
