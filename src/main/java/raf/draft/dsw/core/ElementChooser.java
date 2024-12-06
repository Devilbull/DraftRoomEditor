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

        // Dodajemo dugmadi na panel
        panel.add(doorButton);
        panel.add(bedButton);
        panel.add(tableButton);
        panel.add(wardrobeButton);
        panel.add(showerButton);
        panel.add(washingMachineButton);
        panel.add(boilerButton);
        panel.add(sinkButton);
        panel.add(toiletButton);

        // Kreiramo pop-up prozor
        int option = JOptionPane.showOptionDialog(
                null,  // frame koji poziva prozor
                panel,  // panel sa dugmadi
                "Select Element to Add",  // Naslov prozora
                JOptionPane.DEFAULT_OPTION,  // Opcije za dugmadi
                JOptionPane.PLAIN_MESSAGE,  // Ikona prozora
                null,  // Ikona prozora
                null,  // Nema posebnih opcija za dugmadi
                null   // Nema podrazumevanog dugmeta
        );

        // Provera da li je korisnik zatvorio prozor bez izbora
        if (option == JOptionPane.CLOSED_OPTION) {
            System.out.println("Dialog closed without selection.");
        }

        return  str[0];
    }
}