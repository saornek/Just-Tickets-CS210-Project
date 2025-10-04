package model;

import java.util.ArrayList;

public class Customer {

    public Customer(String name){}

    // Effects: Returns the list of the customer's registered events.
    public ArrayList<Event> getRegisteredEvents() {
        return null;
    }

    // Requires: event != null
    // Modifies: this.registeredEventsList and event
    // Effects: Adds the given event to the list of registered events.
    public void registerToEvent(Event event) {}

    // Requires: event != null
    // Modifies: this.registeredEventsList and event
    // Effects: Removes the given event to the list of registered events.
    public void unregisterFromEvent(Event event){}

    // Effects: Return unique ID for created for organizer object
    public String getID() {
        return "";
    }  
}
