package raf.draft.dsw.core;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ElementChooser {

    public static String showElementChooser() {
        // Kreiramo panel sa GridLayout-om
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10)); // 5 redova, 2 kolone
        panel.setPreferredSize(new Dimension(300, 250));  // Dimenzije panela

        // Dodajemo dugmadi za svaki element
        JButton doorButton = new JButton("Door");
        JButton bedButton = new JButton("Bed");
        JButton tableButton = new JButton("Table");
        JButton wardrobeButton = new JButton("Wardrobe");
        JButton showerButton = new JButton("Bathtub");
        JButton washingMachineButton = new JButton("Washing Machine");
        JButton boilerButton = new JButton("Boiler");
        JButton sinkButton = new JButton("Sink");
        JButton toiletButton = new JButton("Toilet");
        final String[] str = {null};
        // Dodajemo akcije za dugmadi
        doorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               str[0] = "Door";
                // Pozovi funkcionalnost za kreiranje vrata
            }
        });

        bedButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                str[0] = "Bed";

            }
        });

        tableButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                str[0] = "Table";

            }
        });

        wardrobeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                str[0] = "Wardrobe";
                // Pozovi funkcionalnost za kreiranje ormara
            }
        });

        showerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                str[0] = "Bathtub";

            }
        });

        washingMachineButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                str[0] = "WashingMachine";

            }
        });

        boilerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                str[0] = "Boiler";

            }
        });

        sinkButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                str[0] = "Sink";

            }
        });

        toiletButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                str[0] = "Toilet";

            }
        });


        panel.add(doorButton);
        panel.add(bedButton);
        panel.add(tableButton);
        panel.add(wardrobeButton);
        panel.add(showerButton);
        panel.add(washingMachineButton);
        panel.add(boilerButton);
        panel.add(sinkButton);
        panel.add(toiletButton);


        int option = JOptionPane.showOptionDialog(
                null,
                panel,  // panel sa dugmadi
                "Select Element to Add",  // Naslov prozora
                JOptionPane.DEFAULT_OPTION,  // Opcije za dugmadi
                JOptionPane.PLAIN_MESSAGE,  // Ikona prozora
                null,  // Ikona prozora
                null,  // Nema posebnih opcija za dugmadi
                null   // Nema podrazumevanog dugmeta
        );


        if (option == JOptionPane.CLOSED_OPTION) {
            System.out.println("Dialog closed without selection.");
        }

        return  str[0];
    }

    public static Dimension askForDimensions() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));

        JTextField widthField = new JTextField();
        JTextField heightField = new JTextField();

        panel.add(new JLabel("Width (in cm):"));
        panel.add(widthField);
        panel.add(new JLabel("Height (in cm):"));
        panel.add(heightField);

        int result = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Enter Bed Dimensions",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            try {
                int width = Integer.parseInt(widthField.getText());
                int height = Integer.parseInt(heightField.getText());

                if (width <= 0 || height <= 0) {
                    JOptionPane.showMessageDialog(null, "Dimensions must be positive numbers.", "Error", JOptionPane.ERROR_MESSAGE);
                    return askForDimensions();
                }

                return new Dimension(width, height);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter valid numeric values.", "Error", JOptionPane.ERROR_MESSAGE);
                return askForDimensions();
            }
        }

        return null;
    }

}