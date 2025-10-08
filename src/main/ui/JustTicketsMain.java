// Initializes the Project

package ui;

import javax.swing.*;
import java.awt.*;

public class JustTicketsMain extends JFrame {
    public static final String LANDING = "landing";
    public static final String LOGIN = "login";
    public static final String ORG = "organizer";
    public static final String ATT = "attendee";

    CardLayout layout = new CardLayout();
    JPanel panel = new JPanel(layout);

    AppState state = new AppState();

    // Role Pages
    OrganizerPage organizerPage;
    AttendeePage attendeePage;

    public JustTicketsMain() {
        super("JustTickets Home Screen");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        // Create and add all pages
        panel.add(new LandingPanel(this, state), LANDING);
        panel.add(new LoginPanel(this, state), LOGIN);

        organizerPage = new OrganizerPage(this, state);
        panel.add(organizerPage, ORG);

        attendeePage = new AttendeePage(this, state);
        panel.add(attendeePage, ATT);

        add(panel);
        showPage(LANDING);
    }

    public void showPage(String name) {
        layout.show(panel, name);
        if (ORG.equals(name)) {
            organizerPage.refreshAll();
        }
        if (ATT.equals(name)) {
            attendeePage.refreshAll();
        } 
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new JustTicketsMain().setVisible(true));
    }
}