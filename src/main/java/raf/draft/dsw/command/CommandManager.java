package raf.draft.dsw.command;

import com.sun.tools.javac.Main;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.controller.ActionType;
import raf.draft.dsw.gui.swing.view.MainFrame;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class CommandManager {
    private List<AbstractCommand> commands = new ArrayList<AbstractCommand>();
    private int currentCommandIndex = 0;

    public void doCommand(){
        if(currentCommandIndex < commands.size()){
            commands.get(currentCommandIndex++).doCommand();

            SwingUtilities.updateComponentTreeUI(MainFrame.getInstance().getDraftTree().getDraftTreeView());
            MainFrame.getInstance().getActionManager().getAction(ActionType.UNDO).setEnabled(true);
        }
        if(currentCommandIndex==commands.size()){
            MainFrame.getInstance().getActionManager().getAction(ActionType.REDO).setEnabled(false);
        }
    }

    public void undoCommand(){
        if(currentCommandIndex > 0){
            MainFrame.getInstance().getActionManager().getAction(ActionType.REDO).setEnabled(true);
            commands.get(--currentCommandIndex).undoCommand();
            SwingUtilities.updateComponentTreeUI(MainFrame.getInstance().getDraftTree().getDraftTreeView());
        }
        if(currentCommandIndex==0){
            MainFrame.getInstance().getActionManager().getAction(ActionType.UNDO).setEnabled(false);
        }
    }

    public void addCommand(AbstractCommand command){
        MainFrame.getInstance().getDesktop().getTabbedPane().getProject().makeChange();
        while(commands.size() > currentCommandIndex){
            commands.remove(currentCommandIndex);
        }
        commands.add(command);
        doCommand();
    }

}
