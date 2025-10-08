// Organizer custom page with three simple sections: Create, Edit/Cancel, Browse My Events
package ui;

import model.Event;

import javax.swing.*;
import java.awt.*;

public class OrganizerPage extends JPanel {
    private final AppState state;

    // Cards for Functionality
    private static final String CREATE = "create";
    private static final String EDIT = "edit";
    private static final String BROWSE = "browse";

    private CardLayout innerLayout = new CardLayout();
    private JPanel innerCards = new JPanel(innerLayout);

    // Create Fields
    private JTextField nameField = new JTextField(18);
    private JTextField locField = new JTextField(18);
    private JTextField capField = new JTextField(6);
    private JTextField priceField = new JTextField(6);

    // Edit/Control Fields
    private DefaultListModel<Event> editModel = new DefaultListModel<>();
    private JList<Event> editList = new JList<>(editModel);
    private JTextField eNameField = new JTextField(18);
    private JTextField eLocField = new JTextField(18);
    private JTextField eCapField = new JTextField(6);
    private JTextField ePriceField = new JTextField(6);

    // Browse Fields
    private DefaultListModel<Event> browseModel = new DefaultListModel<>();
    private JList<Event> browseList = new JList<>(browseModel);

    public OrganizerPage(JustTicketsMain app, AppState state) {
        this.state = state;
        setLayout(new BorderLayout());

        // top bar
        JPanel top = new JPanel();
        top.add(new JLabel("Organizer Dashboard"));
        JButton signOutButton = new JButton("Sign out");
        signOutButton.addActionListener(e -> {
            state.currentOrganizer = null;
            state.pendingRole = null;
            app.showPage(JustTicketsMain.LANDING);
        });
        top.add(Box.createHorizontalStrut(10));
        top.add(signOutButton);
        add(top, BorderLayout.NORTH);

        // left menu
        JPanel left = new JPanel();
        left.setLayout(new GridLayout(4, 1, 4, 8));

        JButton createButton = new JButton("Create Event");
        createButton.addActionListener(e -> {
            innerLayout.show(innerCards, CREATE);
        });

        JButton editButton = new JButton("Edit/Cancel Event");
        editButton.addActionListener(e -> {
            refreshEdit();
            innerLayout.show(innerCards, EDIT);
        });

        JButton browseButton = new JButton("Browse My Events");
        browseButton.addActionListener(e -> {
            refreshBrowse();
            innerLayout.show(innerCards, BROWSE);
        });

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            app.showPage(JustTicketsMain.LANDING);
        });

        left.add(createButton);
        left.add(editButton);
        left.add(browseButton);
        left.add(backButton);
        add(left, BorderLayout.WEST);

        // Inner - Create and Edit Page
        innerCards.add(createPanel(), CREATE);
        innerCards.add(editPanel(), EDIT);
        innerCards.add(browsePanel(), BROWSE);
        add(innerCards, BorderLayout.CENTER);
    }

    // Create
    private JPanel createPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(5, 5, 5, 5);
        gc.fill = GridBagConstraints.HORIZONTAL;

        int r = 0;

        // Grids for Aesthetic
        gc.gridy = r;
        gc.gridx = 0;
        panel.add(new JLabel("Name:"), gc);
        gc.gridx = 1;
        panel.add(nameField, gc);

        r++;
        gc.gridy = r;
        gc.gridx = 0;
        panel.add(new JLabel("Location:"), gc);
        gc.gridx = 1;
        panel.add(locField, gc);

        r++;
        gc.gridy = r;
        gc.gridx = 0;
        panel.add(new JLabel("Capacity:"), gc);
        gc.gridx = 1;
        panel.add(capField, gc);

        r++;
        gc.gridy = r;
        gc.gridx = 0;
        panel.add(new JLabel("Price:"), gc);
        gc.gridx = 1;
        panel.add(priceField, gc);

        r++;
        gc.gridy = r;
        gc.gridx = 1;
        JButton createConfirmButton = new JButton("Create");
        createConfirmButton.addActionListener(e -> {
            onCreate();
        });
        panel.add(createConfirmButton, gc);

        return panel;
    }

    private void onCreate() {
        if (state.currentOrganizer == null) {
            JOptionPane.showMessageDialog(this, "Not logged in as organizer.");
            return;
        }

        String name = nameField.getText().trim();
        String location = locField.getText().trim();
        int capacity = parseInt(capField.getText(), 0);
        double price = parseDouble(priceField.getText(), 0.0);

        if (name.isEmpty() || location.isEmpty() || capacity <= 0) {
            JOptionPane.showMessageDialog(this, "Fill name, location, positive capacity.");
            return;
        }

        Event event = new Event(name, location, capacity, price);
        state.addEvent(state.currentOrganizer, event);

        nameField.setText("");
        locField.setText("");
        capField.setText("");
        priceField.setText("");

        JOptionPane.showMessageDialog(this, "Event created.");
    }

    // Edit/Delete Event
    private JPanel editPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        editList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panel.add(new JScrollPane(editList), BorderLayout.WEST);

        JPanel form = new JPanel();
        form.setLayout(new GridLayout(5, 2, 6, 6));
        form.add(new JLabel("Name:"));
        form.add(eNameField);
        form.add(new JLabel("Location:"));
        form.add(eLocField);
        form.add(new JLabel("Capacity:"));
        form.add(eCapField);
        form.add(new JLabel("Price:"));
        form.add(ePriceField);

        JButton applyButton = new JButton("Apply Changes");
        applyButton.addActionListener(e -> {
            onApplyEdit();
        });

        JButton cancelButton = new JButton("Cancel Event");
        cancelButton.addActionListener(e -> {
            onCancelEvent();
        });

        form.add(applyButton);
        form.add(cancelButton);
        panel.add(form, BorderLayout.CENTER);

        editList.addListSelectionListener(e -> {
            onSelectEdit();
        });

        return panel;
    }

    private void onSelectEdit() {
        Event event = editList.getSelectedValue();
        if (event == null) {
            return;
        }

        // Adjust if your Event getters use different names
        eNameField.setText(event.getName());
        eLocField.setText(event.getEventLocation());
        eCapField.setText(String.valueOf(event.getCapacity()));
        ePriceField.setText(String.valueOf(event.getTicketPrice()));
    }

    private void onApplyEdit() {
        Event event = editList.getSelectedValue();
        if (event == null) {
            JOptionPane.showMessageDialog(this, "Select an event.");
            return;
        }

        String name = eNameField.getText().trim();
        String location = eLocField.getText().trim();
        int capacity = parseInt(eCapField.getText(), event.getCapacity());
        double price = parseDouble(ePriceField.getText(), event.getTicketPrice());

        // Keep existing values if fields are left blank
        if (!name.isEmpty()) {
            event.setEventName(name);
        }
        if (!location.isEmpty()) {
            event.setEventLocation(location);
        }
        event.setCapacity(capacity);
        event.setTicketPrice(price);

        editList.repaint();
        JOptionPane.showMessageDialog(this, "Updated.");
    }

    private void onCancelEvent() {
        Event event = editList.getSelectedValue();
        if (event == null) {
            return;
        }

        int ok = JOptionPane.showConfirmDialog(this, "Cancel this event?", "Confirm", JOptionPane.OK_CANCEL_OPTION);
        if (ok == JOptionPane.OK_OPTION) {
            state.removeEvent(state.currentOrganizer, event);
            refreshEdit();
        }
    }

    // Browse through events
    private JPanel browsePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(browseList), BorderLayout.CENTER);
        return panel;
    }

    // Helpers

    // Why are we parsing?
    // When users type into a JTextField, the input is always stored as a string.
    // The Event class stores capacity as an int and price as a double. So a conversion is needed

    private int parseInt(String s, int def) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            return def;
        }
    }

    private double parseDouble(String s, double def) {
        try {
            return Double.parseDouble(s.trim());
        } catch (Exception e) {
            return def;
        }
    }

    public void refreshAll() {
        refreshEdit();
        refreshBrowse();
    }

    private void refreshEdit() {
        editModel.clear();

        if (state.currentOrganizer == null) {
            return;
        }

        for (Event event : state.eventsBy(state.currentOrganizer)) {
            editModel.addElement(event);
        }
    }

    private void refreshBrowse() {
        browseModel.clear();

        if (state.currentOrganizer == null) {
            return;
        }

        for (Event event : state.eventsBy(state.currentOrganizer)) {
            browseModel.addElement(event);
        }
    }
}
