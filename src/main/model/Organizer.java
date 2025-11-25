package model;

import java.util.ArrayList;
import java.util.UUID;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Represents an event organizer
 * This class models the key tasks of an event organizer such as
 * viewing and registering created events from a list,
 * seeing registered events and unregistering from registered events. 
 */

public class Organizer {
    private String organizerName;
    private final String userID;
    private ArrayList<Event> eventList;

    // Effects: Initializes an Organizer with given name.
    //          creates a random user ID for organizer,
    //          creates an empty created event list 
    public Organizer(String name) {
        organizerName = name;
        userID = UUID.randomUUID().toString();
        eventList = new ArrayList<Event>();
    }

    // Modifies: this.CreatedEventsList
    // Effects: Creates an event object with the given parameters and
    // add the event to the list of the customer's registered events.
    // logs that the created event was created by owner.
    public void createEvent(String name, String location, int capacity, double price) {
        Event newEvent = new Event(name, location, capacity, price);
        eventList.add(newEvent);

        EventLog.getInstance().logEvent(
            new EventForLog("Organizer " + organizerName + " created event: " + name));
    }

    // Modifies: event
    // Effects: Changes an event object with the given parameters.
    // logs that the chaged event was changed by owner.
    public void editEvent(Event event, String name, String location, int capacity, double price) {
        event.setEventName(name);
        event.setEventLocation(location);
        event.setCapacity(capacity);
        event.setTicketPrice(price);

        EventLog.getInstance().logEvent(
            new EventForLog("Organizer " + organizerName + " edited event: " + name));
    }

    // Modifies: this.CreatedEventsList
    // Effects: Returns the list of the customer's registered events.
    // logs that the cancelled event was cancelled by owner.
    public void cancelEvent(Event event) {
        String eventName = event.getName();

        eventList.remove(event);
        event = null;
        EventLog.getInstance().logEvent(
            new EventForLog("Organizer " + organizerName + " cancelled event: " + eventName));
    }

    // Effects: Returns the list of the organizer's created events.
    public ArrayList<Event> viewOrganizedEvents() {
        return eventList;
    }

    // Effects: Return name for organizer object
    public String getName() {
        return organizerName;
    }

    // Effects: Return unique ID for created for organizer object
    public String getID() {
        return userID;
    }

    // EFFECTS: converts this Organizer to a JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("organizerName", organizerName);
        json.put("userID", userID);

        JSONArray eventsArray = new JSONArray();
        for (Event e : eventList) {
            eventsArray.put(e.toJson());
        }
        json.put("createdEvents", eventsArray);

        return json;
    }

}
