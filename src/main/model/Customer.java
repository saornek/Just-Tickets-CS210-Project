package model;

import java.util.ArrayList;
import java.util.UUID;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * This is an example:
 * Represents an future event customer
 * This class models the key tasks of an event customer such as
 * creating/editing/cancelling an event and viewing already organized events.
 */

public class Customer {
    private String customerName;
    private final String userID;
    private ArrayList<Event> eventList;

    // Customer: Initializes an Customer with given name.
    //          creates a random user ID for customer,
    //          creates an empty registered event list 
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

    // EFFECTS: converts this Customer to a JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("customerName", customerName);
        json.put("userID", userID);

        JSONArray eventsArray = new JSONArray();
        for (Event e : eventList) {
            eventsArray.put(e.toJson());
        }
        json.put("registeredEvents", eventsArray);

        return json;
    }
}
