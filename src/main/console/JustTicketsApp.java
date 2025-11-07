package console;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Event;
import model.Customer;
import model.Organizer;
import persistence.JsonReader;
import persistence.JsonWriter;


/**
 * Represents the console-based version of the JustTickets application.
 *
 * This application manages an event-ticketing system in which organizers can
 * create, view, and edit events, and attendees can browse and register
 * for available events. The application reads and writes data to JSON files for
 * persistence between sessions.
 * 
 * */

public class JustTicketsApp {

    private Scanner input;
    private List<Organizer> organizers;
    private List<Customer> customers;
    private List<Event> allEvents;

    // MODIFIES: this
    // EFFECTS: initializes lists, loads saved data (if present),
    //          runs the main interactive loop, and saves data on exit
    public JustTicketsApp() {
        organizers = new ArrayList<>();
        customers = new ArrayList<>();
        allEvents = new ArrayList<>();

        runJustTickets();
        System.out.println("\nGoodbye!");
    }

    // MODIFIES: this
    // EFFECTS: runs main loop that lets user choose organizer, attendee, or quit
    private void runJustTickets() {
        boolean keepGoing = true;
        input = new Scanner(System.in);

        while (keepGoing) {
            displayLanding();
            String command = input.next().toLowerCase();

            switch (command) {
                case "o":
                    runOrganizer();
                    break;
                case "a":
                    runAttendee();
                    break;
                case "u":
                    loadAllData();
                    break;
                case "s":
                    saveAllData();
                    break;
                case "q":
                    keepGoing = false;
                    break;
                default:
                    System.out.println("Selection not valid...");
                    break;
            }
        }
    }

    // === ORGANIZER METHODS ===

    // MODIFIES: this
    // EFFECTS: logs in an existing organizer or creates a new one,
    //          and then displays the organizer menu loop
    private void runOrganizer() {

        Organizer organizer = organizerLogin();

        // Proceed with organizer menu flow using matched or new organizer
        boolean keepGoing = true;
        while (keepGoing) {
            displayOrganizerMenu();
            String command = input.next().toLowerCase();

            switch (command) {
                case "c":
                    createEvent(organizer);
                    break;
                case "v":
                    viewMyEvents(organizer);
                    break;
                case "e":
                    editEvent(organizer);
                    break;
                case "q":
                    keepGoing = false;
                    break;
                default:
                    System.out.println("Invalid selection...");
                    break;
            }
        }
    }

    // REQUIRES: organizer != null
    // MODIFIES: organizer, allEvents
    // EFFECTS: prompts user for event details, creates a new event,
    //          adds it to organizer’s list and to allEvents list
    private void createEvent(Organizer organizer) {
        System.out.print("Event name: ");
        String name = input.next();
        System.out.print("Location: ");
        String location = input.next();
        System.out.print("Capacity: ");
        int capacity = input.nextInt();
        System.out.print("Ticket price: ");
        double price = input.nextDouble();

        organizer.createEvent(name, location, capacity, price);
        Event createdEvent = organizer.viewOrganizedEvents()
                .get(organizer.viewOrganizedEvents().size() - 1);
        allEvents.add(createdEvent);
    }

    // REQUIRES: organizer != null
    // EFFECTS: displays all events created by this organizer
    private void viewMyEvents(Organizer organizer) {
        List<Event> list = organizer.viewOrganizedEvents();
        if (list.isEmpty()) {
            System.out.println("No events created yet.");
        } else {
            System.out.println("\nYour Events:");
            for (Event e : list) {
                System.out.println(e.toString());
            }
        }
    }

    // REQUIRES: organizer != null
    // MODIFIES: selected Event in organizer’s list
    // EFFECTS: lets organizer select and edit an event’s name, location,
    //          capacity, and price
    private void editEvent(Organizer organizer) {
        List<Event> list = organizer.viewOrganizedEvents();
        if (list.isEmpty()) {
            return;
        }

        System.out.println("\nSelect event to edit (0 to cancel):");
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ") " + list.get(i).toString());
        }
        System.out.print("Choice: ");
        int selection = readIntInRange(0, list.size());
        if (selection == 0) {
            return;
        }

        Event e = list.get(selection - 1);
        System.out.print("New name: ");
        String name = input.next();
        System.out.print("New location: ");
        String location = input.next();
        System.out.print("New capacity: ");
        int capacity = input.nextInt();
        System.out.print("New price: ");
        double price = input.nextDouble();

        organizer.editEvent(e, name, location, capacity, price);
    }

    // === ATTENDEE METHODS ===

    // MODIFIES: this
    // EFFECTS: logs in existing attendee or creates new one,
    //          and then runs attendee interaction loop
    private void runAttendee() {

        Customer attendee = customerLogin();

        boolean keepGoing = true;
        while (keepGoing) {
            displayAttendeeMenu();
            String command = input.next().toLowerCase();

            switch (command) {
                case "b":
                    browseAndRegister(attendee);
                    break;
                case "v":
                    viewMyRegistrations(attendee);
                    break;
                case "q":
                    keepGoing = false;
                    break;
                default:
                    System.out.println("Invalid selection...");
                    break;
            }
        }
    }

    // REQUIRES: attendee != null
    // MODIFIES: attendee
    // EFFECTS: displays list of available events, allows attendee
    //          to register for one
    private void browseAndRegister(Customer attendee) {
        if (allEvents.isEmpty()) {
            System.out.println("No events available.");
            return;
        }

        System.out.println("\nAvailable Events:");
        for (int i = 0; i < allEvents.size(); i++) {
            System.out.println((i + 1) + ") " + allEvents.get(i).toString());
        }

        System.out.print("Enter event # to register (0 to cancel): ");
        int choice = readIntInRange(0, allEvents.size());
        if (choice == 0) {
            System.out.println("Cancelled.");
            return;
        }

        Event selectedEvent = allEvents.get(choice - 1);
        attendee.registerToEvent(selectedEvent);
        System.out.println("Registration successful!");
    }

    // REQUIRES: attendee != null
    // EFFECTS: displays all events attendee is registered for
    private void viewMyRegistrations(Customer attendee) {
        List<Event> my = attendee.getRegisteredEvents();
        if (my == null || my.isEmpty()) {
            System.out.println("You have no registered events.");
            return;
        }

        System.out.println("\nMy Registered Events:");
        for (int i = 0; i < my.size(); i++) {
            System.out.println((i + 1) + ") " + my.get(i).toString());
        }
    }

    // === JSON LOAD/SAVE FUNCTIONALITY ===

    // MODIFIES: this
    // EFFECTS: loads organizers and customers from JSON files
    private void loadAllData() {
        JsonReader organizerReader = new JsonReader("./data/organizers.json");
        JsonReader customerReader = new JsonReader("./data/customers.json");

        try {
            organizers = organizerReader.readOrganizers();
            System.out.println("Loaded Organizer Data.");
        } catch (IOException e) {
            System.out.println("No saved organizers found or error reading file.");
            organizers = new ArrayList<>();
        }

        try {
            customers = customerReader.readCustomers();
            System.out.println("Loaded Customer Data.");
        } catch (IOException e) {
            System.out.println("No saved customers found or error reading file.");
            customers = new ArrayList<>();
        }

        allEvents.clear();
        for (Organizer o : organizers) {
            allEvents.addAll(o.viewOrganizedEvents());
        }
    }

    // MODIFIES: external files 
    //           ("./data/organizers.json", "./data/customers.json")
    // EFFECTS: saves all organizers and customers to JSON files
    private void saveAllData() {
        try {
            JsonWriter writer = new JsonWriter("./data/organizers.json");
            writer.open();
            writer.writeOrganizers(organizers);
            writer.close();

            JsonWriter writer2 = new JsonWriter("./data/customers.json");
            writer2.open();
            writer2.writeCustomers(customers);
            writer2.close();

            System.out.println("Data saved successfully to JSON files!");

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // === DISPLAY HELPERS ===

    // EFFECTS: prints main landing menu options to console
    private void displayLanding() {
        System.out.println("\n===Welcome to JustTickets!===");
        System.out.println("\to -> Organizer");
        System.out.println("\ta -> Attendee");
        System.out.println("\tu -> Upload Previous Data");
        System.out.println("\ts -> Save Current Data");
        System.out.println("\tq -> Quit");
        System.out.print("Select: ");
    }

    // EFFECTS: prints organizer menu options to console
    private void displayOrganizerMenu() {
        System.out.println("\n===Organizer Menu===");
        System.out.println("\tc -> Create Event");
        System.out.println("\tv -> View My Events");
        System.out.println("\te -> Edit Event");
        System.out.println("\tq -> Back to Main");
        System.out.print("Select: ");
    }

    // EFFECTS: prints attendee menu options to console
    private void displayAttendeeMenu() {
        System.out.println("\n===Attendee Menu===");
        System.out.println("\tb -> Browse Events");
        System.out.println("\tv -> View Registered Events");
        System.out.println("\tq -> Back to Main");
        System.out.print("Select: ");
    }

    // === OTHER HELPERS ===

    // MODIFIES: this
    // EFFECTS: checks JSON if it's an existing organizer and returns organizer
    private Organizer organizerLogin() {
        System.out.print("\nEnter organizer name: ");
        String name = input.next();
        System.out.println("");

        // Look for existing organizer with this name
        Organizer organizer = null;
        for (Organizer o : organizers) {
            if (o.getName().equalsIgnoreCase(name)) {
                organizer = o;
                System.out.println("Welcome back, " + name + "!");
                break;
            }
        }

        // If not found, create new and add to list
        if (organizer == null) {
            organizer = new Organizer(name);
            organizers.add(organizer);
            System.out.println("Welcome, " + name + "!");
        }

        return organizer;
    }

    // MODIFIES: this
    // EFFECTS: checks JSON if it's an existing customer and returns customer
    private Customer customerLogin() {
        System.out.print("\nEnter attendee name: ");
        String name = input.next();
        System.out.println("");

        // Look for existing customer with the name
        Customer attendee = null;
        for (Customer c : customers) {
            if (c.getName().equalsIgnoreCase(name)) {
                attendee = c;
                System.out.println("Welcome back, " + name + "!");
                break;
            }
        }

        // If not found, create new and add to list
        if (attendee == null) {
            attendee = new Customer(name);
            customers.add(attendee);
            System.out.println("Welcome, " + name + "!");
        }

        return attendee;
    }

    // EFFECTS: reads an int in [min, max]
    private int readIntInRange(int min, int max) {
        while (true) {
            if (input.hasNextInt()) {
                int v = input.nextInt();
                if (v >= min && v <= max) {
                    return v;
                }
            } else {
                input.next();
            }
        }
    }
}
