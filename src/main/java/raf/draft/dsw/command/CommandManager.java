package raf.draft.dsw.command;

import com.sun.tools.javac.Main;
import lombok.Getter;
import lombok.Setter;
import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.controller.ActionType;
import raf.draft.dsw.gui.swing.view.MainFrame;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Getter
@Setter
public class CommandManager {

    private List<AbstractCommand> commands = new ArrayList<AbstractCommand>();
    private int currentCommandIndex = 0;

    public boolean canUndo() {
        return currentCommandIndex > 0;
    }

    public boolean canRedo() {
        return currentCommandIndex < commands.size();
    }

    private void updateUndoRedoState() {
        SwingUtilities.invokeLater(() -> {
            MainFrame.getInstance().getActionManager().getAction(ActionType.UNDO).setEnabled(canUndo());
            MainFrame.getInstance().getActionManager().getAction(ActionType.REDO).setEnabled(canRedo());
        });
    }

    public void doCommand() {
        if (currentCommandIndex < commands.size()) {
            commands.get(currentCommandIndex++).doCommand();
            SwingUtilities.updateComponentTreeUI(MainFrame.getInstance().getDraftTree().getDraftTreeView());
            updateUndoRedoState();
        }
    }

    public void undoCommand() {
        if (currentCommandIndex > 0) {
            commands.get(--currentCommandIndex).undoCommand();
            SwingUtilities.updateComponentTreeUI(MainFrame.getInstance().getDraftTree().getDraftTreeView());
            updateUndoRedoState();
        }
    }

    public void addCommand(AbstractCommand command) {
        MainFrame.getInstance().getDesktop().getTabbedPane().getProject().makeChange();
        while (commands.size() > currentCommandIndex) {
            commands.remove(currentCommandIndex);
        }
        commands.add(command);
        doCommand();
    }
}
