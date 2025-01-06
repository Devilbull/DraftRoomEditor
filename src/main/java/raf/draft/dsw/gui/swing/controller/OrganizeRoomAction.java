package raf.draft.dsw.gui.swing.controller;

import raf.draft.dsw.core.ApplicationFramework;
import raf.draft.dsw.gui.swing.tree.DraftTree;
import raf.draft.dsw.gui.swing.tree.model.DraftTreeItem;
import raf.draft.dsw.gui.swing.view.MainFrame;
import raf.draft.dsw.gui.swing.view.painters.*;
import raf.draft.dsw.message.ErrorType;
import raf.draft.dsw.model.nodes.DraftNode;
import raf.draft.dsw.model.structures.Room;
import raf.draft.dsw.model.structures.items.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import java.util.Random;

public class OrganizeRoomAction extends AbstractRoomAction{
    private final HashMap<String, Integer> elementCounters;
    public OrganizeRoomAction() {
        elementCounters = new HashMap<>();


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
        for (String element : new String[]{
                "Bed", "Bathtub", "Boiler", "Door", "Sink", "Table", "Toilet",
                "Wardrobe", "WashingMachine"
        }) {
            elementCounters.put(element, 0);
        }
        showOrganizeRoomDialog(node,0);

    }

    public void showOrganizeRoomDialog(DraftNode node,int elementNumber) {

        JTextField widthField = new JTextField(5);
        JTextField heightField = new JTextField(5);

        int n = ((Room)node).getWidth();
        int m = ((Room)node).getHeight();
        final int[] maxN = {0};
        final int[] maxM = {0};

        JComboBox<String> elementsComboBox = new JComboBox<>(new String[]{
                "Bed","Bathtub","Boiler","Door","Sink","Table","Toilet",
                "Wardrobe","WashingMachine"
        });



        DefaultListModel<RoomItem> addedElementsModel = new DefaultListModel<>();
        JList<RoomItem> addedElementsList = new JList<>(addedElementsModel);

        // adding X for every element so it can be deleted
        addedElementsList.setCellRenderer((list, value, index, isSelected, cellHasFocus) -> {
            JPanel panel = new JPanel(new BorderLayout());
            JLabel itemLabel = new JLabel(value.getName()+" ("+((int)value.getDimensions().getWidth())
                                                                +" x "+((int)value.getDimensions().getHeight())+")");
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
                        maxN[0] = 0;
                        maxM[0] = 0;


                        for (int i = 0; i < addedElementsModel.size(); i++) {
                            RoomItem rItem = addedElementsModel.getElementAt(i);
                            Dimension itemDimension = rItem.getDimensions();
                            maxN[0] = Math.max(maxN[0], itemDimension.width);
                            maxM[0] = Math.max(maxM[0], itemDimension.height);
                        }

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
                Dimension elementDimensions = new Dimension(width, height);
                int tmpN = 0;
                int tmpM = 0;

                //Adding of elements
                if(width > maxN[0]){
                    tmpN = maxN[0];
                    maxN[0] = width;
                }
                if(height > maxM[0]){
                    tmpM = maxM[0];
                    maxM[0] = height;
                }
                int rows = n/maxN[0];
                int cols = m/maxM[0];

                if(rows*cols < 1){
                    JOptionPane.showMessageDialog(null, "Room too small for new element!", "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if(addedElementsModel.size() >= rows*cols){
                    if(maxN[0] != tmpN && tmpN != 0){
                        maxN[0] = tmpN;
                    }
                    if(maxM[0] != tmpM && tmpM != 0){
                        maxM[0] = tmpM;
                    }

                    JOptionPane.showMessageDialog(null, "Room is full of element!", "Information", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

                int count = elementCounters.get(selectedItem) + 1;
                elementCounters.put(selectedItem, count);
                String itemName = selectedItem + " " + count;

                switch (selectedItem) {
                    case "Bed":
                        Bed bed = new Bed(itemName, ((Room) node), 0, 0, elementDimensions, 0);
                        addedElementsModel.addElement(bed);
                        break;
                    case "Door":
                        Door door = new Door(itemName, ((Room) node), 0, 0, elementDimensions, 0);
                        addedElementsModel.addElement(door);
                        break;
                    case "Sink":
                        Sink sink = new Sink(itemName, ((Room) node), 0, 0, elementDimensions, 0);
                        addedElementsModel.addElement(sink);
                        break;
                    case "Toilet":
                        Toilet toilet = new Toilet(itemName, ((Room) node), 0, 0, elementDimensions, 0);
                        addedElementsModel.addElement(toilet);
                        break;
                    case "Table":
                        Table table = new Table(itemName, ((Room) node), 0, 0, elementDimensions, 0);
                        addedElementsModel.addElement(table);
                        break;
                    case "Bathtub":
                        Bathtub bathtub = new Bathtub(itemName, ((Room) node), 0, 0, elementDimensions, 0);
                        addedElementsModel.addElement(bathtub);
                        break;
                    case "Boiler":
                        Boiler boiler = new Boiler(itemName, ((Room) node), 0, 0, elementDimensions, 0);
                        addedElementsModel.addElement(boiler);
                        break;
                    case "Wardrobe":
                        Wardrobe wardrobe = new Wardrobe(itemName, ((Room) node), 0, 0, elementDimensions, 0);
                        addedElementsModel.addElement(wardrobe);
                        break;
                    case "WashingMachine":
                        WashingMachine washingMachine = new WashingMachine(itemName, ((Room) node), 0, 0, elementDimensions, 0);
                        addedElementsModel.addElement(washingMachine);
                        break;
                    case null:
                        break;
                    default:
                        throw new IllegalStateException("Unexpected value: " + selectedItem);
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
            if(!((Room)node).getRoomView().getPainters().isEmpty()){
                for(int i = ((Room)node).getRoomView().getPainters().size()-1; i >= 0; i--){
                    RoomElementPainter rep = ((Room)node).getRoomView().getPainters().get(i);
                    DraftTree draftTree = MainFrame.getInstance().getDraftTree();
                    DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), rep.getRoomItem());
                    MainFrame.getInstance().getDraftTree().removeNode(roomDraftTree);
                }
            }
            ((Room)node).getRoomView().getCommandManager().getCommands().clear();
            ((Room)node).getRoomView().getCommandManager().setCurrentCommandIndex(0);

            int cols = n/maxN[0];
            int rows = m/maxM[0];


            Random r = new Random();
            for (int i = addedElementsModel.getSize() - 1; i > 0; i--) {
                int j = r.nextInt(i + 1);

                RoomItem temp = addedElementsModel.getElementAt(i);
                addedElementsModel.set(i, addedElementsModel.getElementAt(j));
                addedElementsModel.set(j, temp);
            }

            int[][] matrix = new int[n][m];

            for(int i = 0; i < rows; i++) {
                for(int j=0; j < cols; j++){
                    matrix[i][j] = -1;
                }
            }

            int top = 0, bottom = rows - 1;
            int left = 0, right = cols - 1;
            int count = 0;
            int k = addedElementsList.getModel().getSize();

            while (top <= bottom && left <= right && count < k) {
                // top
                for (int i = left; i <= right && count < k; i++) {
                    matrix[top][i] = count++;
                }
                top++;

                // right
                for (int i = top; i <= bottom && count < k; i++) {
                    matrix[i][right] = count++;
                }
                right--;

                // bottom
                for (int i = right; i >= left && count < k; i--) {
                    matrix[bottom][i] = count++;
                }
                bottom--;

                // left
                for (int i = bottom; i >= top && count < k; i--) {
                    matrix[i][left] = count++;
                }
                left++;
            }
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {


                    if (matrix[i][j] != -1) {

                        RoomItem item = addedElementsList.getModel().getElementAt(matrix[i][j]);
                        int offsetX = (int) (-item.getPixelDimensions().getWidth()*((Room)node).getRoomView().getScale());
                        int offsetY = (int) (-item.getPixelDimensions().getHeight()*((Room)node).getRoomView().getScale());

                        double scale = ((Room)node).getRoomView().getScale();
                        double cellWidth = (n/(1.0*cols)) ;
                        double rowWidth = (m/(1.0*rows));

                        double scaledWidth = scale*cmToPixels(cellWidth);
                        double scaledHeight = scale*cmToPixels(rowWidth);

                        int x = (int) (scaledWidth* j + ((Room) node).getX());
                        int y = (int) (scaledHeight * i + ((Room) node).getY());

                        if(i !=0 && j == 0){//zuto donje levo
                            y+=offsetY+((int)scaledHeight);
                        }else if(i < rows-1 && j== cols-1){//zeleni desno gore
                            x+=offsetX+((int)scaledWidth);
                        }else if(i == rows-1 && j > 0){
                            x+=offsetX+((int)scaledWidth);
                            y+=offsetY+((int)scaledHeight);
                        }


                        item.setX(x);
                        item.setY(y);

                        String str = item.getName().split(" ")[0];
                        switch (str) {
                            case "Bed":
                                BedPainter bedPainter = new BedPainter((Bed) item);
                                ((Room) node).getRoomView().getPainters().add(bedPainter);
                                break;

                            case "Door":
                                DoorPainter doorPainter = new DoorPainter((Door) item);
                                ((Room) node).getRoomView().getPainters().add(doorPainter);
                                break;

                            case "Sink":
                                SinkPainter sinkPainter = new SinkPainter((Sink) item);
                                ((Room) node).getRoomView().getPainters().add(sinkPainter);
                                break;

                            case "Toilet":
                                ToiletPainter toiletPainter = new ToiletPainter((Toilet) item);
                                ((Room) node).getRoomView().getPainters().add(toiletPainter);
                                break;

                            case "Table":
                                TablePainter tablePainter = new TablePainter((Table) item);
                                ((Room) node).getRoomView().getPainters().add(tablePainter);
                                break;

                            case "Bathtub":
                                BathtubPainter bathtubPainter = new BathtubPainter((Bathtub) item);
                                ((Room) node).getRoomView().getPainters().add(bathtubPainter);
                                break;

                            case "Boiler":
                                BoilerPainter boilerPainter = new BoilerPainter((Boiler) item);
                                ((Room) node).getRoomView().getPainters().add(boilerPainter);
                                break;

                            case "Wardrobe":
                                WardrobePainter wardrobePainter = new WardrobePainter((Wardrobe) item);
                                ((Room) node).getRoomView().getPainters().add(wardrobePainter);
                                break;

                            case "WashingMachine":
                                WashingMachinePainter washingMachinePainter = new WashingMachinePainter((WashingMachine) item);
                                ((Room) node).getRoomView().getPainters().add(washingMachinePainter);
                                break;

                            default:
                                throw new IllegalStateException("Unexpected value: " + str);
                        }

                        DraftTree draftTree = MainFrame.getInstance().getDraftTree();
                        DraftTreeItem roomDraftTree = draftTree.findDraftTreeItem(draftTree.getRoot(), node);
                        MainFrame.getInstance().getDraftTree().addChild(roomDraftTree, item);
                    }
                }
            }






            JOptionPane.showMessageDialog(null, "Room organized successfully!", "Info", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Room creation canceled.", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }


    public int cmToPixels(double cm) {
        final double DPI = Toolkit.getDefaultToolkit().getScreenResolution(); // Dots Per Inch (npr. 96 na standardnom ekranu)
        final double CM_TO_INCH = 0.393701; // 1 cm = 0.393701 inča
        return (int) (cm * CM_TO_INCH * DPI);
    }

}
