package model;

import java.util.ArrayList;


/**
 * Represents an event with general admission tickets.
 * This class models the key properties of an event such as name, location,
 * status, capacity, and customers who have purchased tickets.
 * It allows registering customers (selling tickets) and querying ticket sales.
 */
public class Event {

    // Effects: Initializes an event with given values (name, location, capacity, ticket price) 
    // and default or empty or zero values such as tickets sold, status, customers list.
    public Event(String name, String location, int Capacity, double price) {
    }

    // Requires: name != null
    // Modifies: this.name
    // Effects: Sets the event name to the given value.
    public String setEventName(String name) {
        return ""; //stub
    }

    // Effects: Returns the event name.
    public String getName() {
        return "";
    }

    // Requires: location != null
    // Modifies: this.location
    // Effects: Sets the location of the event to the given value.
    public void setEventLocation(String Location) {}

    // Return: the current event location
    public String getEventLocation() {
        return ""; //stub
    }

    // Requires: capacity >= 0 && capacity <= customers.size()
    // Modifies: this.capacity
    // Effects: Sets the maximum number of customers who can attend the event.
    public void setCapacity(int capacity) {}

    // Effects: Returns the maximum number of customers allowed for the event.
    public int getCapacity() {
        return 0; // stub
    }

    // Requires: customer != null && (customers.size() + 1) <= this.capacity
    // Modifies: this.customers
    // Effects: Adds the given customer to the list of registered customers (tickets sold).
    public void registerCustomer(Customer customer) {}

    // Effects: Returns number of customers registered (tickets sold).
    public int getTicketsSold() {
        return 0; // stub
    }

    // Effects: Returns list of customers who have tickets for this event.
    public ArrayList<Customer> getCustomers() {
        return null; // stub
    }

    // Effects: Returns true if tickets are available, False if capacity is reached.
    public Boolean getStatus() {
        return false; // stub
    }

    // Effect: Returns the current ticket price
    public Double getTicketPrice(){
        return 0.0;
    }

    // Requires: price >= 0.0
    // Modifies: this.ticketPrice
    // Effects: Sets the ticket price to the given positive value.
    public void setTicketPrice(double price) {
    }


}
