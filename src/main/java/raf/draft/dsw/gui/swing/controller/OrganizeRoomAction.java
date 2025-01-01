package raf.draft.dsw.gui.swing.controller;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.items.Bed;
import raf.draft.dsw.model.structures.items.RoomItem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class OrganizeRoomAction extends AbstractRoomAction{
    public OrganizeRoomAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(
                KeyEvent.VK_N, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/orgRoom.png",40,30));
        putValue(NAME, "Organize my room");
        putValue(SHORT_DESCRIPTION, "Organize my room");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        DraftTreeItem selected = MainFrame.getInstance().getDraftTree().getSelectedNode();
        if(selected == null){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.NOTHING_SELECTED);
            return;
        }

        DraftNode node = selected.getDraftNode();
        if(!(node instanceof Room)){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.CANNOT_ORGANIZE_ROOM_TO_SELECTED_NODE);
            return;
        }
        if(((Room) node).getHeight() == 0){
            ApplicationFramework.getInstance().getMessageGenerator().generateMessage(ErrorType.ROOM_NOT_INITIALIZE);
            return;
        }
        showOrganizeRoomDialog(node);

    }

    public void showOrganizeRoomDialog(DraftNode node) {

        JTextField widthField = new JTextField(5);
        JTextField heightField = new JTextField(5);


        JComboBox<String> elementsComboBox = new JComboBox<>(new String[]{
                "Bed","Bathtub","Boiler","Door","Sink","Table","Toilet",
                "Wardrobe","WashingMachine"
        });



        DefaultListModel<RoomItem> addedElementsModel = new DefaultListModel<>();
        JList<RoomItem> addedElementsList = new JList<>(addedElementsModel);

        // adding X for every element so it can be deleted
        addedElementsList.setCellRenderer((list, value, index, isSelected, cellHasFocus) -> {
            JPanel panel = new JPanel(new BorderLayout());
            JLabel itemLabel = new JLabel(value.getName());
            JButton deleteButton = new JButton("X");


            deleteButton.setMargin(new Insets(2, 5, 2, 5));
            deleteButton.setFocusable(false);


            deleteButton.addActionListener(e -> {

                addedElementsModel.removeElement(value);
            });


            panel.add(itemLabel, BorderLayout.CENTER);
            panel.add(deleteButton, BorderLayout.EAST);


            if (isSelected) {
                panel.setBackground(list.getSelectionBackground());
                panel.setForeground(list.getSelectionForeground());
            } else {
                panel.setBackground(list.getBackground());
                panel.setForeground(list.getForeground());
            }

            return panel;
        });

        // Add mouse listener to the JList to detect where the click happens
        addedElementsList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                int index = addedElementsList.locationToIndex(e.getPoint());
                if (index != -1) {

                    Rectangle bounds = addedElementsList.getCellBounds(index, index);
                    if (bounds != null && e.getPoint().x > bounds.x + bounds.width - 30) {
                        RoomItem item = addedElementsModel.getElementAt(index);
                        addedElementsModel.removeElement(item);
                    }
                }
            }
        });


        JButton addButton = new JButton("Add Item");
        addButton.addActionListener(e -> {
            try {
                int width = Integer.parseInt(widthField.getText());
                int height = Integer.parseInt(heightField.getText());
                String selectedItem = (String) elementsComboBox.getSelectedItem();
                //Adding of elements
                if (selectedItem != null) {

                    RoomItem newItem = new Bed(selectedItem, node, 0, 0, new Dimension(width, height), 0);
                    addedElementsModel.addElement(newItem);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        null,
                        "Enter valid numbers for width and height!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });


        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(3, 2, 5, 5));
        inputPanel.add(new JLabel("Width (cm):"));
        inputPanel.add(widthField);
        inputPanel.add(new JLabel("Height (cm):"));
        inputPanel.add(heightField);
        inputPanel.add(new JLabel("Choose Item:"));
        inputPanel.add(elementsComboBox);


        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);


        JScrollPane scrollPane = new JScrollPane(addedElementsList);


        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        int result = JOptionPane.showConfirmDialog(
                null,
                mainPanel,
                "Organize My Room",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );
        //Msg we can edit them to popUp if something else fails
        if (result == JOptionPane.OK_OPTION) {
            JOptionPane.showMessageDialog(null, "Room organized successfully!", "Info", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Room creation canceled.", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }




}
