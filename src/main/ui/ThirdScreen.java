package ui;

import model.*;

import javax.swing.*;
import java.awt.*;

public class ThirdScreen extends JFrame {
    private User user;
    private JFrame parent;

    public ThirdScreen(User user, JFrame parent) {
        this.user = user;
        this.parent = parent;

        setTitle("Dashboard");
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

        JLabel greetingLabel = new JLabel("Hello, " + user.getRole() + " " + user.getName(), SwingConstants.CENTER);
        greetingLabel.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        add(greetingLabel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        if ("Organizer".equalsIgnoreCase(user.getRole())) {
            JButton createEventButton = new JButton("Create Event");
            JButton manageEventButton = new JButton("Manage My Events");
            JButton viewEventsButton = new JButton("View My Events");

            buttonPanel.add(createEventButton);
            buttonPanel.add(manageEventButton);
            buttonPanel.add(viewEventsButton);

            createEventButton.addActionListener(e -> openCreateEventScreen());
            manageEventButton.addActionListener(e -> openOrganizerEventManagement());
            viewEventsButton.addActionListener(e -> openViewEventsScreen());

        } else if ("Customer".equalsIgnoreCase(user.getRole())) {
            JButton findEventsButton = new JButton("Find Events");
            JButton viewTicketsButton = new JButton("View My Tickets");
            JButton fillerButton = new JButton();
            fillerButton.setVisible(false);

            buttonPanel.setLayout(new GridLayout(3, 1, 10, 10));
            buttonPanel.add(findEventsButton);
            buttonPanel.add(viewTicketsButton);
            buttonPanel.add(fillerButton);

            findEventsButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Find Events clicked"));
            viewTicketsButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "View My Tickets clicked"));
        }
    }

    private void openCreateEventScreen() {
        if (user instanceof OrganizerUser) {
            Organizer organizer = ((OrganizerUser) user).getOrganizer();
            CreateEventScreen screen = new CreateEventScreen(organizer, this);
            screen.setVisible(true);
            this.setVisible(false);
        }
    }

    private void openOrganizerEventManagement() {
        if (user instanceof OrganizerUser) {
            Organizer organizer = ((OrganizerUser) user).getOrganizer();
            OrganizerEventManagementScreen screen = new OrganizerEventManagementScreen(organizer, this);
            screen.setVisible(true);
            this.setVisible(false);
        }
    }

    private void openViewEventsScreen() {
        if (user instanceof OrganizerUser) {
            Organizer organizer = ((OrganizerUser) user).getOrganizer();
            ViewEventsScreen screen = new ViewEventsScreen(organizer, this);
            screen.setVisible(true);
            this.setVisible(false);
        }
    }
}
