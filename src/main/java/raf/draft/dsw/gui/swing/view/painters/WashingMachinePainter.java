package raf.draft.dsw.gui.swing.view.painters;

import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.model.structures.items.WashingMachine;

import java.awt.*;
import java.awt.geom.Point2D;

public class WashingMachinePainter extends RoomElementPainter {
    private WashingMachine washingMachine;

    public WashingMachinePainter(WashingMachine washingMachine) {
        roomItem = washingMachine;
        this.washingMachine = washingMachine;
    }

    @Override
    public void paint(Graphics2D g, double scale,double oldScale) {

    }


    @Override
    public boolean elementAt(Point2D point, RoomView roomView) {
        return false;
    }
}
