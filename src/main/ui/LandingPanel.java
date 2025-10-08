// Lets user choose Organizer or Attendee before login.

package ui;

import javax.swing.*;
import java.awt.*;

public class LandingPanel extends JPanel {
    public LandingPanel(JustTicketsMain app, AppState state) {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Welcome to JustTickets", JLabel.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 24f));
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JButton organizerButton = new JButton("Organizer");
        organizerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        organizerButton.addActionListener(e -> {
            state.pendingRole = AppState.Role.ORGANIZER;
            app.showPage(JustTicketsMain.LOGIN);
        });

        JButton attendeeButton = new JButton("Attendee");
        attendeeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        attendeeButton.addActionListener(e -> {
            state.pendingRole = AppState.Role.ATTENDEE; 
            app.showPage(JustTicketsMain.LOGIN); 
        });

        center.add(Box.createVerticalStrut(24));
        center.add(organizerButton);
        center.add(Box.createVerticalStrut(12));
        center.add(attendeeButton);

        add(center, BorderLayout.CENTER);
    }
}