package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;


/**
 * Represents an event with general admission tickets.
 * This class models the key properties of an event such as name, location,
 * status, capacity, and customers who have purchased tickets.
 * It allows registering customers (selling tickets) and querying ticket sales.
 */
public class Event {
    private String eventName;
    private String eventLocation;
    private int eventCapacity;
    private double ticketPrice;
    private ArrayList<Customer> customerList;


    // Effects: Initializes an event with given values (name, location, capacity, ticket price) 
    // and default or empty or zero values such as tickets sold, status, customers list.
    public Event(String name, String location, int capacity, double price) {
        eventName = name;
        eventLocation = location;
        eventCapacity = capacity;
        ticketPrice = price;
        customerList = new ArrayList<Customer>();
    }

    // Requires: name != null
    // Modifies: this.name
    // Effects: Sets the event name to the given value.
    public void setEventName(String name) {
        eventName = name;
    }

    // Effects: Returns the event name.
    public String getName() {
        return eventName;
    }

    // Requires: location != null
    // Modifies: this.location
    // Effects: Sets the location of the event to the given value.
    public void setEventLocation(String location) {
        eventLocation = location;
    }

    // Return: the current event location
    public String getEventLocation() {
        return eventLocation;
    }

    // Requires: capacity >= 0 && capacity <= customers.size()
    // Modifies: this.capacity
    // Effects: Sets the maximum number of customers who can attend the event.
    public void setCapacity(int capacity) {
        eventCapacity = capacity;
    }

    // Effects: Returns the maximum number of customers allowed for the event.
    public int getCapacity() {
        return eventCapacity;
    }

    // Requires: customer != null && (customers.size() + 1) <= this.capacity
    // Modifies: this.customers
    // Effects: Adds the given customer to the list of registered customers (tickets sold).
    public void registerCustomer(Customer customer) {
        customerList.add(customer);
    }

    // Requires: customerList != null
    // Modifies: this.customerList
    // Effects: Removes the given customer to the list of registered customers.
    public void unregisterCustomer(Customer customer) {
        customerList.remove(customer);
    }


    // Effects: Returns number of customers registered (tickets sold).
    public int getTicketsSold() {
        return customerList.size();
    }

    // Effects: Returns list of customers who have tickets for this event.
    public ArrayList<Customer> getCustomers() {
        return customerList;
    }

    // Effects: Returns true if tickets are available, False if capacity is reached.
    public Boolean getStatus() {
        if (customerList.size() < eventCapacity) {
            return true;
        }
        return false;
    }

    // Effect: Returns the current ticket price
    public Double getTicketPrice() {
        return ticketPrice;
    }

    // Requires: price >= 0.0
    // Modifies: this.ticketPrice
    // Effects: Sets the ticket price to the given positive value.
    public void setTicketPrice(double price) {
        ticketPrice = price;
    }

    // Effects: Returns a tring representation of the event details for UI,
    //          including its name, location, capacity, and ticket price.
    @Override
    public String toString() {
        return eventName + " @ " + eventLocation 
            +  " (Capacity: " + eventCapacity 
            +  ", Price: $" + String.format("%.2f", ticketPrice) + ")";
    }

     // EFFECTS: converts this Event to a JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("eventName", eventName);
        json.put("eventLocation", eventLocation);
        json.put("eventCapacity", eventCapacity);
        json.put("ticketPrice", ticketPrice);

        JSONArray customersArray = new JSONArray();
        for (Customer c : customerList) {
            customersArray.put(c.getName());
        }
        json.put("registeredCustomers", customersArray);

        return json;
    }
}
