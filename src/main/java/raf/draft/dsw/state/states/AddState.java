package raf.draft.dsw.state.states;

import raf.draft.dsw.command.commands.AddCommand;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.core.ElementChooser;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.mainViews.RoomView;
import raf.draft.dsw.gui.swing.view.painters.*;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.items.*;
import raf.draft.dsw.state.State;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.Point2D;
import java.util.Objects;

public class AddState implements State {
    @Override
    public void mouseClicked(Point2D localPosition, RoomView roomView) {

        // If user clicked at another object
        for(RoomElementPainter rep : roomView.getPainters()){
            if(rep.elementAt(localPosition, roomView)){
                return;
            }
        }
        String str = ElementChooser.showElementChooser();

        // Pitamo korisnika za dimenzije objekta (npr. Door, Bed, Sink, itd.)
        Dimension elementDimensions = ElementChooser.askForDimensions();
        if (elementDimensions == null) {
            return;
        }
        AddCommand addCommand = new AddCommand(roomView,localPosition,str,elementDimensions, null);
        ApplicationFramework.getInstance().getCommandManager().addCommand(addCommand);

    }


    @Override
    public void mousePressed(Point2D position, RoomView roomView) {
//        System.out.println("mousePressed working");
    }

    @Override
    public void mouseDragged(Point2D startingPosition, RoomView roomView) {
//        System.out.println("mouseDragged working");
    }

    @Override
    public void mouseReleased(Point2D endingPosition, RoomView roomView) {
//        System.out.println("mouseReleased working");
    }

    @Override
    public void mouseWheelMoved(Point2D position, RoomView roomView, MouseWheelEvent e) {
//        System.out.println("mouseWheelMoved working");
    }


}
