package model;

import java.util.ArrayList;
import java.util.UUID;

public class Customer {
    private String customerName;
    private final String userID;
    private ArrayList<Event> eventList;

    public Customer(String name) {
        customerName = name;
        userID = UUID.randomUUID().toString();
        eventList = new ArrayList<Event>();
    }

    // Effects: Returns the list of the customer's registered events.
    public ArrayList<Event> getRegisteredEvents() {
        return eventList;
    }

    // Requires: event != null
    // Modifies: this.registeredEventsList and event
    // Effects: Adds the given event to the list of registered events.
    public void registerToEvent(Event event) {
        event.registerCustomer(this);
        eventList.add(event);
    }

    // Requires: event != null
    // Modifies: this.registeredEventsList and event
    // Effects: Removes the given event to the list of registered events.
    public void unregisterFromEvent(Event event) {
        event.unregisterCustomer(this);
        eventList.remove(event);
    }

    // Effects: Return unique ID for created for organizer object
    public String getID() {
        return userID;
    }
    
    // Effects: Return unique ID for created for organizer object
    public String getName() {
        return customerName;
    }  
}
