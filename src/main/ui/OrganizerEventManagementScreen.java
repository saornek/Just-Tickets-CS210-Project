package ui;

import model.Event;
import model.Organizer;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class OrganizerEventManagementScreen extends JFrame {
    private Organizer organizer;
    private JFrame parent;  // The dashboard frame to return to

    private DefaultListModel<Event> eventListModel;
    private JList<Event> eventJList;

    private JTextField nameField;
    private JTextField locationField;
    private JTextField capacityField;
    private JTextField priceField;

    private JButton updateButton;
    private JButton cancelButton;

    public OrganizerEventManagementScreen(Organizer organizer, JFrame parent) {
        this.organizer = organizer;
        this.parent = parent;

        setTitle("Manage My Events - " + organizer.getName());
        setSize(400, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton backButton = new JButton("Back");
        topPanel.add(backButton);
        add(topPanel, BorderLayout.NORTH);

        backButton.addActionListener(e -> {
            this.dispose();
            if (parent != null) {
                parent.setVisible(true);
            }
        });

        setupUI();
        loadEvents();
    }

    private void setupUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        eventListModel = new DefaultListModel<>();
        eventJList = new JList<>(eventListModel);
        eventJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        eventJList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                                                          int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Event) {
                    Event event = (Event) value;
                    setText(event.getName());
                }
                return this;
            }
        });

        JScrollPane listScrollPane = new JScrollPane(eventJList);
        listScrollPane.setPreferredSize(new Dimension(150, 0));
        mainPanel.add(listScrollPane, BorderLayout.WEST);

        eventJList.addListSelectionListener(e -> populateFields());

        JPanel detailPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        detailPanel.setBorder(BorderFactory.createTitledBorder("Event Details"));

        detailPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        detailPanel.add(nameField);

        detailPanel.add(new JLabel("Location:"));
        locationField = new JTextField();
        detailPanel.add(locationField);

        detailPanel.add(new JLabel("Capacity:"));
        capacityField = new JTextField();
        detailPanel.add(capacityField);

        detailPanel.add(new JLabel("Price:"));
        priceField = new JTextField();
        detailPanel.add(priceField);

        mainPanel.add(detailPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        updateButton = new JButton("Update Event");
        cancelButton = new JButton("Cancel Event");

        buttonPanel.add(updateButton);
        buttonPanel.add(cancelButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        updateButton.addActionListener(e -> updateEvent());
        cancelButton.addActionListener(e -> cancelEvent());

        updateButton.setEnabled(false);
        cancelButton.setEnabled(false);
    }

    private void loadEvents() {
        eventListModel.clear();
        ArrayList<Event> events = organizer.viewOrganizedEvents();
        for (Event event : events) {
            eventListModel.addElement(event);
        }
    }

    private void populateFields() {
        Event selectedEvent = eventJList.getSelectedValue();
        if (selectedEvent == null) {
            clearFields();
            updateButton.setEnabled(false);
            cancelButton.setEnabled(false);
            return;
        }

        nameField.setText(selectedEvent.getName());
        locationField.setText(selectedEvent.getEventLocation());
        capacityField.setText(String.valueOf(selectedEvent.getCapacity()));
        priceField.setText(String.format("%.2f", selectedEvent.getTicketPrice()));

        updateButton.setEnabled(true);
        cancelButton.setEnabled(true);
    }

    private void clearFields() {
        nameField.setText("");
        locationField.setText("");
        capacityField.setText("");
        priceField.setText("");
    }

    private void updateEvent() {
        Event selectedEvent = eventJList.getSelectedValue();
        if (selectedEvent == null) {
            JOptionPane.showMessageDialog(this, "Select an event to update.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String name = nameField.getText().trim();
            String location = locationField.getText().trim();
            int capacity = Integer.parseInt(capacityField.getText().trim());
            double price = Double.parseDouble(priceField.getText().trim());

            if (name.isEmpty() || location.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name and Location cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (capacity < 0 || price < 0) {
                JOptionPane.showMessageDialog(this, "Capacity and Price must be positive numbers.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            organizer.editEvent(selectedEvent, name, location, capacity, price);

            eventJList.repaint();
            JOptionPane.showMessageDialog(this, "Event updated successfully.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for capacity and price.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cancelEvent() {
        Event selectedEvent = eventJList.getSelectedValue();
        if (selectedEvent == null) {
            JOptionPane.showMessageDialog(this, "Select an event to cancel.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to cancel this event?", "Confirm Cancel", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            organizer.cancelEvent(selectedEvent);
            loadEvents();
            clearFields();
            JOptionPane.showMessageDialog(this, "Event cancelled.");
        }
    }
}
