package ui;

import model.Organizer;

import javax.swing.*;
import java.awt.*;

public class CreateEventScreen extends JFrame {
    private Organizer organizer;
    private JFrame parent;

    public CreateEventScreen(Organizer organizer, JFrame parent) {
        this.organizer = organizer;
        this.parent = parent;

        setTitle("Create New Event");
        setSize(400, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton backButton = new JButton("Back");
        topPanel.add(backButton);
        add(topPanel, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Event Details"));

        JTextField nameField = new JTextField();
        JTextField locationField = new JTextField();
        JTextField capacityField = new JTextField();
        JTextField priceField = new JTextField();

        panel.add(new JLabel("Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Location:"));
        panel.add(locationField);

        panel.add(new JLabel("Capacity:"));
        panel.add(capacityField);

        panel.add(new JLabel("Price:"));
        panel.add(priceField);

        JButton createButton = new JButton("Create Event");
        panel.add(new JLabel());
        panel.add(createButton);

        add(panel, BorderLayout.CENTER);

        createButton.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                String location = locationField.getText().trim();
                int capacity = Integer.parseInt(capacityField.getText().trim());
                double price = Double.parseDouble(priceField.getText().trim());

                if (name.isEmpty() || location.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter name and location.");
                    return;
                }
                if (capacity < 0 || price < 0) {
                    JOptionPane.showMessageDialog(this, "Capacity and price must be positive.");
                    return;
                }

                organizer.createEvent(name, location, capacity, price);
                JOptionPane.showMessageDialog(this, "Event created!");
                this.dispose();
                parent.setVisible(true);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
            }
        });

        backButton.addActionListener(e -> {
            this.dispose();
            parent.setVisible(true);
        });
    }
}
