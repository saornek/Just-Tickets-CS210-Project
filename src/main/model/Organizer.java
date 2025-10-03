package model;

import java.util.ArrayList;

public class Organizer {

    public Organizer(String name) {}

    // Modifies: this.CreatedEventsList
    // Effects: Creates an event object with the given parameters and
    // add the event to the list of the customer's registered events.
    public void createEvent(String name, String location, int Capacity, double price) {}

    // Modifies: event
    // Effects: Changes an event object with the given parameters.
    public void editEvent(Event event, String name, String location, int Capacity, double price){}

    // Modifies: this.CreatedEventsList
    // Effects: Returns the list of the customer's registered events.
    public void cancelEvent(Event event){}

    // Effects: Returns the list of the organizer's created events.
    public ArrayList<Event> viewOrganizedEvents() {
        return null;
    }

    // Effects: Return unique ID for created for organizer object
    public String getID() {
        return "";
    }
}
