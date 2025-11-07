package console;

import javax.swing.JFrame;

import model.*;

/**
 * The main GUI-based application for the JustTickets system.
 *
 * Allows Organizers and Attendees to manage and
 * register for events.
 *
 */
public class JustTicketsGui extends JFrame {

    // MODIFIES: this
    // EFFECTS:  displays splash screen, 
    //           optionally loads saved data, then launches GUI
    public JustTicketsGui() {
        // TODO: stub
    }

    
    // REQUIRES: /logo.png
    // MODIFIES: this
    // EFFECTS: shows splash screen with image and text for 5 seconds
    private void showSplashScreen() {}

    
    // MODIFIES: this
    // EFFECTS: initializes main frame, sets exit confirmation popup, 
    //          and makes frame visible
    private void setupFrame() {}

    // MODIFIES: this
    // EFFECTS: displays main landing menu for selecting Organizer or Attendee
    private void showLandingPanel() {}

    // === ORGANIZER METHODS ===

    // REQUIRES: non-null name entered by user
    // MODIFIES: this.organizers
    // EFFECTS: logs in existing organizer or creates new one, then shows Organizer menu
    private void organizerLogin() {}

    // REQUIRES: organizer != null
    // MODIFIES: this
    // EFFECTS: displays organizer menu with options to create, view, or edit events
    private void createEvent(Organizer organizer) {}

    // REQUIRES: organizer != null
    // EFFECTS: displays all events organized by the given organizer
    private void viewEvents(Organizer organizer) {}

    // REQUIRES: organizer != null
    // MODIFIES: event
    // EFFECTS: lets organizer select and edit event details
    private void editEvent(Organizer organizer) {}

    // === CUSTOMER METHODS ===

    // REQUIRES: none
    // MODIFIES: this.customers
    // EFFECTS: logs in existing customer or creates new one, then shows Attendee menu
    private void attendeeLogin() {}

    // REQUIRES: attendee != null
    // MODIFIES: this
    // EFFECTS: displays attendee menu (browse, view, back)
    private void showAttendeeMenu(Customer attendee) {}

    // REQUIRES: attendee != null
    // MODIFIES: attendee
    // EFFECTS: displays all available events and allows attendee to register
    private void browseAndRegister(Customer attendee) {}

    // REQUIRES: attendee != null
    // EFFECTS: displays all events attendee is registered for
    private void viewMyRegistrations(Customer attendee) {}

    // MODIFIES: this, allEvents
    // EFFECTS: loads organizers/customers from JSON; 
    //          if not found, initializes empty lists
    private void loadAllData() {}

    // MODIFIES: external files 
    //          (./data/organizers.json, ./data/customers.json)
    // EFFECTS: saves all organizers and customers to JSON
    private void saveAllData() {}
}
