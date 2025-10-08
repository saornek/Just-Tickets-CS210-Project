package ui;

// Import Libraries
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JustTicketsMain extends JFrame {

    public JustTicketsMain() {
        setTitle("JustTickets");
        setSize(400, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Create a label for the image placeholder
        // Image not added yet.
        JLabel imageLabel = new JLabel("[Image Placeholder]", SwingConstants.CENTER);
        imageLabel.setPreferredSize(new Dimension(360, 200));
        add(imageLabel, BorderLayout.NORTH);

        // Create Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 1, 10, 30));

        JButton organizerButton = new JButton("Organizer");
        organizerButton.setFont(new Font("Arial", Font.BOLD, 24));
        buttonPanel.add(organizerButton);

        JButton attendeeButton = new JButton("Attendee");
        attendeeButton.setFont(new Font("Arial", Font.BOLD, 24));
        buttonPanel.add(attendeeButton);

        JPanel paddingPanel = new JPanel(new BorderLayout());
        paddingPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        paddingPanel.add(buttonPanel, BorderLayout.CENTER);
        add(paddingPanel, BorderLayout.CENTER);

        // Action Listener for Buttons
        organizerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openNextScreen("Organizer");
            }
        });

        attendeeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openNextScreen("Attendee");
            }
        });
    }

    // Open Login Page
    private void openNextScreen(String role) {
        LoginScreen nextScreen = new LoginScreen(role);
        nextScreen.setVisible(true);

        this.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new JustTicketsMain().setVisible(true);
            }
        });
    }
}
