package persistence;

import model.Customer;
import model.Event;
import model.Organizer;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

// Citation: Modeled after UBC CPSC 210 JsonSerializationDemo


// Represents a reader that reads Organizer
// and Customer from JSON data stored in file.
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads list of Organizers from file and returns it;
    // throws IOException if an error occurs reading data from the file
    public List<Organizer> readOrganizers() throws IOException {
        String jsonData = readFile(source);
        JSONArray jsonArray = new JSONArray(jsonData);
        return parseOrganizerList(jsonArray);
    }

    // EFFECTS: reads list of Customers from file and returns it;
    // throws IOException if an error occurs reading data from the file
    public List<Customer> readCustomers() throws IOException {
        String jsonData = readFile(source);
        JSONArray jsonArray = new JSONArray(jsonData);
        return parseCustomerList(jsonArray);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        return new String(Files.readAllBytes(Paths.get(source)));
    }

    // EFFECTS: parses list of Organizers from JSON array and returns it
    private List<Organizer> parseOrganizerList(JSONArray jsonArray) {
        List<Organizer> organizers = new ArrayList<>();
        for (Object obj : jsonArray) {
            JSONObject jsonObject = (JSONObject) obj;
            organizers.add(parseOrganizer(jsonObject));
        }
        return organizers;
    }

    // EFFECTS: parses Organizer from JSON object and returns it
    private Organizer parseOrganizer(JSONObject jsonObject) {
        String name = jsonObject.getString("organizerName");
        Organizer organizer = new Organizer(name);
        JSONArray eventsArray = jsonObject.getJSONArray("createdEvents");

        for (Object obj : eventsArray) {
            JSONObject nextEvent = (JSONObject) obj;
            Event e = parseEvent(nextEvent);
            organizer.viewOrganizedEvents().add(e); // directly add parsed events
        }

        return organizer;
    }

    // EFFECTS: parses list of Customers from JSON array and returns it
    private List<Customer> parseCustomerList(JSONArray jsonArray) {
        List<Customer> customers = new ArrayList<>();
        for (Object obj : jsonArray) {
            JSONObject jsonObject = (JSONObject) obj;
            customers.add(parseCustomer(jsonObject));
        }
        return customers;
    }

    // EFFECTS: parses Customer from JSON object and returns it
    private Customer parseCustomer(JSONObject jsonObject) {
        String name = jsonObject.getString("customerName");
        Customer customer = new Customer(name);
        JSONArray eventsArray = jsonObject.getJSONArray("registeredEvents");

        for (Object obj : eventsArray) {
            JSONObject nextEvent = (JSONObject) obj;
            Event e = parseEvent(nextEvent);
            customer.getRegisteredEvents().add(e); // directly add parsed events
        }

        return customer;
    }

    // EFFECTS: parses Event from JSON object and returns it
    private Event parseEvent(JSONObject jsonObject) {
        String eventName = jsonObject.getString("eventName");
        String eventLocation = jsonObject.getString("eventLocation");
        int capacity = jsonObject.getInt("eventCapacity");
        double price = jsonObject.getDouble("ticketPrice");

        return new Event(eventName, eventLocation, capacity, price);
    }
}
