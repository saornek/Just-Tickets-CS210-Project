package ui;

import model.Event;
import model.Organizer;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ViewEventsScreen extends JFrame {
    private JFrame parent;

    public ViewEventsScreen(Organizer organizer, JFrame parent) {
        this.parent = parent;

        setTitle("View My Events - " + organizer.getName());
        setSize(400, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton backButton = new JButton("Back");
        topPanel.add(backButton);
        add(topPanel, BorderLayout.NORTH);

        DefaultListModel<Event> eventListModel = new DefaultListModel<>();
        JList<Event> eventJList = new JList<>(eventListModel);
        eventJList.setEnabled(false);  // read-only
        JScrollPane scrollPane = new JScrollPane(eventJList);
        add(scrollPane, BorderLayout.CENTER);

        ArrayList<Event> events = organizer.viewOrganizedEvents();
        for (Event event : events) {
            eventListModel.addElement(event);
        }

        backButton.addActionListener(e -> {
            this.dispose();
            parent.setVisible(true);
        });
    }
}
