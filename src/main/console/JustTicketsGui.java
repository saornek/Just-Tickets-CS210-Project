package console;

import model.*;
import model.Event;
import persistence.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * The main GUI-based application for the JustTickets system.
 *
 * Allows Organizers and Attendees to manage and
 * register for events.
 *
 */
public class JustTicketsGui extends JFrame {
    private final List<Organizer> organizers;
    private final List<Customer> customers;
    private final List<Event> allEvents;
    private JPanel mainPanel;

    // MODIFIES: this
    // EFFECTS: displays splash screen,
    // optionally loads saved data, then launches GUI
    public JustTicketsGui() {
        organizers = new ArrayList<>();
        customers = new ArrayList<>();
        allEvents = new ArrayList<>();

        showSplashScreen();

        int choice = JOptionPane.showConfirmDialog(
                null,
                "Do you want to load previously saved data?",
                "Load Data",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            loadAllData();
            JOptionPane.showMessageDialog(null, "Data loaded successfully.");
        } else {
            JOptionPane.showMessageDialog(null, "Starting with empty data.");
        }

        setupFrame();
        showLandingPanel();
    }


    // logo from: https://vectorportal.com/vector/ticket-booth/35560

    // REQUIRES: /logo.png
    // MODIFIES: this
    // EFFECTS: shows splash screen with image and text for 5 seconds
    private void showSplashScreen() {
        JDialog splash = new JDialog((Frame) null, Dialog.ModalityType.APPLICATION_MODAL);

        JPanel content = new JPanel(new BorderLayout());
        content.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 225, 225)),
                BorderFactory.createEmptyBorder(16, 24, 16, 24)));

        ImageIcon icon = new ImageIcon(getClass().getResource("logo.png"));
        Image scaled = icon.getImage().getScaledInstance(220, -1, Image.SCALE_SMOOTH);
        JLabel center = new JLabel(new ImageIcon(scaled), SwingConstants.CENTER);

        content.add(center, BorderLayout.CENTER);

        JPanel south = new JPanel(new BorderLayout());

        JLabel msg = new JLabel("Loading JustTickets…", SwingConstants.CENTER);
        msg.setFont(new Font("SansSerif", Font.PLAIN, 14));
        msg.setBorder(BorderFactory.createEmptyBorder(12, 8, 8, 8));

        south.add(msg, BorderLayout.NORTH);
        content.add(south, BorderLayout.SOUTH);

        splash.setContentPane(content);
        splash.pack();
        splash.setLocationRelativeTo(null);

        new javax.swing.Timer(5000, e -> {
            splash.dispose();
            ((javax.swing.Timer) e.getSource()).stop();
        }).start();

        splash.setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: initializes main frame, sets exit confirmation popup,
    // and makes frame visible
    private void setupFrame() {
        setTitle("JustTickets 🎟️");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int result = JOptionPane.showConfirmDialog(
                        null,
                        "Do you want to save your data before exiting?",
                        "Save Data",
                        JOptionPane.YES_NO_CANCEL_OPTION);

                if (result == JOptionPane.YES_OPTION) {
                    saveAllData();
                    JOptionPane.showMessageDialog(null, "Data saved successfully!");
                    dispose();
                } else if (result == JOptionPane.NO_OPTION) {
                    dispose();
                }
            }
        });

        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: displays main landing menu for selecting Organizer or Attendee
    private void showLandingPanel() {
        mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridy = 0;

        mainPanel.add(new JLabel("Welcome to JustTickets!", SwingConstants.CENTER), gbc);
        ((JLabel) mainPanel.getComponent(0)).setFont(new Font("Arial", Font.BOLD, 24));

        String[] names = {"Organizer Login", "Attendee Login", "Save Data", "Load Data", "Quit"};
        ActionListener[] actions = {
                e -> organizerLogin(),
                e -> attendeeLogin(),
                e -> saveAllData(),
                e -> loadAllData(),
                e -> dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING))
        };

        for (int i = 0; i < names.length; i++) {
            gbc.gridy++;
            JButton b = new JButton(names[i]);
            b.addActionListener(actions[i]);
            mainPanel.add(b, gbc);
        }

        setContentPane(mainPanel);
        revalidate();
        repaint();
    }


    // REQUIRES: non-null name entered by user
    // MODIFIES: this.organizers
    // EFFECTS: logs in existing organizer or creates new one, then shows Organizer menu
    private void organizerLogin() {
        String name = JOptionPane.showInputDialog(this, "Enter Organizer Name:");
        if (name == null || name.trim().isEmpty()) {
            return;
        }

        Organizer organizer = organizers.stream()
                .filter(o -> o.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElseGet(() -> {
                    Organizer newOrg = new Organizer(name);
                    organizers.add(newOrg);
                    return newOrg;
                });

        showOrganizerMenu(organizer);
    }

    // REQUIRES: organizer != null
    // MODIFIES: this
    // EFFECTS: displays organizer menu with options to create, view, or edit events
    private void showOrganizerMenu(Organizer organizer) {
        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 100, 40, 100));

        JLabel title = new JLabel("Organizer Menu - " + organizer.getName(), SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(title);

        JButton createBtn = new JButton("Create Event");
        JButton viewBtn = new JButton("View My Events");
        JButton editBtn = new JButton("Edit Event");
        JButton backBtn = new JButton("Back");

        panel.add(createBtn);
        panel.add(viewBtn);
        panel.add(editBtn);
        panel.add(backBtn);

        createBtn.addActionListener(e -> createEvent(organizer));
        viewBtn.addActionListener(e -> viewEvents(organizer));
        editBtn.addActionListener(e -> editEventList(organizer));
        backBtn.addActionListener(e -> showLandingPanel());

        setContentPane(panel);
        revalidate();
        repaint();
    }

    // REQUIRES: organizer != null
    // EFFECTS: lets organizer create events
    private void createEvent(Organizer organizer) {
        JTextField nameField = new JTextField();
        JTextField locField = new JTextField();
        JTextField capField = new JTextField();
        JTextField priceField = new JTextField();

        Object[] fields = {
                "Event Name:", nameField,
                "Location:", locField,
                "Capacity:", capField,
                "Ticket Price:", priceField
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Create Event", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String name = nameField.getText();
                String loc = locField.getText();
                int cap = Integer.parseInt(capField.getText());
                double price = Double.parseDouble(priceField.getText());

                organizer.createEvent(name, loc, cap, price);
                allEvents.add(organizer.viewOrganizedEvents().get(organizer.viewOrganizedEvents().size() - 1));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input!");
            }
        }
    }

    // REQUIRES: organizer != null
    // MODIFIES: event
    // EFFECTS: displays all events organized by the given organizer
    private void viewEvents(Organizer organizer) {
        List<Event> list = organizer.viewOrganizedEvents();
        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No events yet!");
            return;
        }

        JTextArea area = new JTextArea(10, 40);
        area.setEditable(false);
        for (Event e : list) {
            area.append(e.toString() + "\n");
        }
        JScrollPane scroll = new JScrollPane(area);
        JOptionPane.showMessageDialog(this, scroll, "My Events", JOptionPane.PLAIN_MESSAGE);
    }

    // REQUIRES: none
    // MODIFIES: this.customers
    // EFFECTS: lets organizer select event for editing details
    private void editEventList(Organizer organizer) {
        List<Event> list = organizer.viewOrganizedEvents();
        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No events to edit!");
            return;
        }

        String[] eventNames = list.stream().map(Event::getName).toArray(String[]::new);
        String selected = (String) JOptionPane.showInputDialog(
                this, "Select Event:", "Edit Event",
                JOptionPane.PLAIN_MESSAGE, null, eventNames, eventNames[0]);

        if (selected == null) {
            return;
        }

        Event event = list.stream().filter(e -> e.getName().equals(selected)).findFirst().orElse(null);
        if (event == null) {
            return;
        }

        editEventEdit(organizer, event);
    }

    // REQUIRES: none
    // MODIFIES: this.organizer, this.event
    // EFFECTS: lets organizer edit the selected event 
    private void editEventEdit(Organizer organizer, Event event) {
        JTextField nameField = new JTextField(event.getName());
        JTextField locField = new JTextField(event.getEventLocation());
        JTextField capField = new JTextField(String.valueOf(event.getCapacity()));
        JTextField priceField = new JTextField(String.valueOf(event.getTicketPrice()));

        Object[] fields = {
                "New Name:", nameField,
                "New Location:", locField,
                "New Capacity:", capField,
                "New Price:", priceField
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Edit Event", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                organizer.editEvent(event,
                        nameField.getText(),
                        locField.getText(),
                        Integer.parseInt(capField.getText()),
                        Double.parseDouble(priceField.getText()));
                JOptionPane.showMessageDialog(this, "Event updated!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input!");
            }
        }
    }

    // REQUIRES: none
    // MODIFIES: this.customers
    // EFFECTS: logs in existing customer or creates new one, then shows Attendee menu
    private void attendeeLogin() {
        String name = JOptionPane.showInputDialog(this, "Enter Attendee Name:");
        if (name == null || name.trim().isEmpty()) {
            return;
        }

        Customer customer = customers.stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElseGet(() -> {
                    Customer newCust = new Customer(name);
                    customers.add(newCust);
                    return newCust;
                });

        showAttendeeMenu(customer);
    }

    // REQUIRES: attendee != null
    // MODIFIES: this
    // EFFECTS: displays attendee menu (browse, view, back)
    private void showAttendeeMenu(Customer attendee) {
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 100, 40, 100));

        JLabel title = new JLabel("Attendee Menu - " + attendee.getName(), SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(title);

        JButton browseBtn = new JButton("Browse & Register");
        JButton viewBtn = new JButton("View My Registrations");
        JButton backBtn = new JButton("Back");

        panel.add(browseBtn);
        panel.add(viewBtn);
        panel.add(backBtn);

        browseBtn.addActionListener(e -> browseAndRegister(attendee));
        viewBtn.addActionListener(e -> viewMyRegistrations(attendee));
        backBtn.addActionListener(e -> showLandingPanel());

        setContentPane(panel);
        revalidate();
        repaint();
    }

    // REQUIRES: attendee != null
    // MODIFIES: attendee
    // EFFECTS: displays all available events and allows attendee to register
    private void browseAndRegister(Customer attendee) {
        if (allEvents.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No available events.");
            return;
        }

        String[] names = allEvents.stream().map(Event::getName).toArray(String[]::new);
        String selected = (String) JOptionPane.showInputDialog(
                this, "Select event to register:", "Browse Events",
                JOptionPane.PLAIN_MESSAGE, null, names, names[0]);

        if (selected == null) {
            return;
        }
        Event selectedEvent = allEvents.stream()
                .filter(e -> e.getName().equals(selected)).findFirst().orElse(null);

        if (selectedEvent != null) {
            attendee.registerToEvent(selectedEvent);
            JOptionPane.showMessageDialog(this, "Successfully registered!");
        }
    }

    // REQUIRES: attendee != null
    // EFFECTS: displays all events attendee is registered for
    private void viewMyRegistrations(Customer attendee) {
        List<Event> my = attendee.getRegisteredEvents();
        if (my == null || my.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No registered events.");
            return;
        }

        JTextArea area = new JTextArea(10, 40);
        area.setEditable(false);
        for (Event e : my) {
            area.append(e.toString() + "\n");
        }
        JScrollPane scroll = new JScrollPane(area);
        JOptionPane.showMessageDialog(this, scroll, "My Registrations", JOptionPane.PLAIN_MESSAGE);
    }

    // === JSON METHODS ===

    // MODIFIES: this, allEvents
    // EFFECTS: loads organizers/customers from JSON;
    // if not found, initializes empty lists
    private void loadAllData() {
        try {
            organizers.clear();
            customers.clear();
            organizers.addAll(new JsonReader("./data/organizers.json").readOrganizers());
            customers.addAll(new JsonReader("./data/customers.json").readCustomers());
            allEvents.clear();
            for (Organizer o : organizers) {
                allEvents.addAll(o.viewOrganizedEvents());
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No saved data found or error reading files.");
        }
    }

    // MODIFIES: external files
    // (./data/organizers.json, ./data/customers.json)
    // EFFECTS: saves all organizers and customers to JSON
    private void saveAllData() {
        try {
            JsonWriter writer1 = new JsonWriter("./data/organizers.json");
            writer1.open();
            writer1.writeOrganizers(organizers);
            writer1.close();

            JsonWriter writer2 = new JsonWriter("./data/customers.json");
            writer2.open();
            writer2.writeCustomers(customers);
            writer2.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving data: " + e.getMessage());
        }
    }

    // === MAIN METHOD ===

    // EFFECTS: launches the JustTickets GUI application
    public static void main(String[] args) {
        SwingUtilities.invokeLater(JustTicketsGui::new);
    }
}