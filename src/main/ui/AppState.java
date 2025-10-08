package ui;

import model.Customer;
import model.Event;
import model.Organizer;

import java.util.*;

public class AppState {
    // Enum defines a fixed set of named constants.
    // It is used when a variable should only have one of a limited set of values.
    public enum Role { ORGANIZER, ATTENDEE }
    public Role pendingRole = null;

    public Organizer currentOrganizer = null;
    public Customer currentCustomer = null;

    // Map is a data structure that stores key-value pairs.
    // Allows you to look up values by keys.
    private final Map<String, Organizer> organizersByName = new HashMap<>();
    private final Map<String, Customer> customersByName = new HashMap<>();

    private final Map<Organizer, List<Event>> orgEvents = new HashMap<>();
    private final Map<Customer, Set<Event>> registrations = new HashMap<>();
    private final Map<Event, Organizer> ownerByEvent = new HashMap<>();

    // Also used set.
    // Set is a collection that contains no duplicate elements.
    // We should not have duplicate users.

    // Logs in an organizer by name
    public Organizer loginOrganizer(String name) {
        Organizer organizer = null;
        if (organizersByName.containsKey(name)) {
            organizer = organizersByName.get(name);
        } else {
            organizer = new Organizer(name);
            organizersByName.put(name, organizer);
        }
        if (!orgEvents.containsKey(organizer)) {
            orgEvents.put(organizer, new ArrayList<>());
        }
        currentOrganizer = organizer;
        currentCustomer = null;
        return organizer;
    }

    // Logs in a customer by name
    public Customer loginCustomer(String name) {
        Customer customer = null;
        if (customersByName.containsKey(name)) {
            customer = customersByName.get(name);
        } else {
            customer = new Customer(name);
            customersByName.put(name, customer);
        }
        if (!registrations.containsKey(customer)) {
            registrations.put(customer, new LinkedHashSet<>());
        }
        currentCustomer = customer;
        currentOrganizer = null;
        return customer;
    }

    // Adds an event for an organizer
    public void addEvent(Organizer organizer, Event event) {
        List<Event> eventList = orgEvents.get(organizer);
        if (eventList == null) {
            eventList = new ArrayList<>();
            orgEvents.put(organizer, eventList);
        }
        eventList.add(event);
        ownerByEvent.put(event, organizer);
    }

    // Removes an event from organizer and cancels related registrations.
    public void removeEvent(Organizer organizer, Event event) {
        List<Event> eventList = orgEvents.get(organizer);
        if (eventList != null) {
            eventList.remove(event);
        }
        ownerByEvent.remove(event);

        for (Set<Event> regSet : registrations.values()) {
            regSet.remove(event);
        }
    }

    // Gets a list of events created by an organizer.
    public List<Event> eventsBy(Organizer organizer) {
        List<Event> eventList = orgEvents.get(organizer);
        if (eventList == null) {
            return new ArrayList<>();
        } else {
            return new ArrayList<>(eventList);
        }
    }
    
    // Gets all events created by all organizers.
    public List<Event> allEvents() {
        List<Event> all = new ArrayList<>();
        for (List<Event> events : orgEvents.values()) {
            for (Event ev : events) {
                all.add(ev);
            }
        }
        return all;
    }

    public Set<Organizer> allOrganizers() {
        return new LinkedHashSet<>(orgEvents.keySet());
    }

    public Organizer ownerOf(Event event) {
        return ownerByEvent.get(event);
    }

    public boolean register(Customer customer, Event event) {
        Set<Event> regSet = registrations.get(customer);
        if (regSet == null) {
            regSet = new LinkedHashSet<>();
            registrations.put(customer, regSet);
        }
        if (regSet.contains(event)) {
            return false;
        }
        int count = 0;
        for (Set<Event> events : registrations.values()) {
            if (events.contains(event)) {
                count++;
            }
        }
        if (count >= event.getCapacity()) {
            return false;
        }
        regSet.add(event);
        return true;
    }

    public void unregister(Customer customer, Event event) {
        Set<Event> regSet = registrations.get(customer);
        if (regSet != null) {
            regSet.remove(event);
        }
    }

    public List<Event> registrationsOf(Customer customer) {
        Set<Event> regSet = registrations.get(customer);
        if (regSet == null) {
            return new ArrayList<>();
        } else {
            return new ArrayList<>(regSet);
        }
    }
}
