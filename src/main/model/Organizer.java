package model;

import java.util.ArrayList;
import java.util.UUID;

public class Organizer {
    private String organizerName;
    private final String userID;
    private ArrayList<Event> eventList;

    public Organizer(String name) {
        organizerName = name;
        userID = UUID.randomUUID().toString();
        eventList = new ArrayList<Event>();
    }

    // Modifies: this.CreatedEventsList
    // Effects: Creates an event object with the given parameters and
    // add the event to the list of the customer's registered events.
    public void createEvent(String name, String location, int capacity, double price) {
        Event newEvent = new Event(name, location, capacity, price);
        eventList.add(newEvent);
    }

    // Modifies: event
    // Effects: Changes an event object with the given parameters.
    public void editEvent(Event event, String name, String location, int capacity, double price) {
        event.setEventName(name);
        event.setEventLocation(location);
        event.setCapacity(capacity);
        event.setTicketPrice(price);
    }

    // Modifies: this.CreatedEventsList
    // Effects: Returns the list of the customer's registered events.
    public void cancelEvent(Event event) {
        eventList.remove(event);
        event = null;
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
}
