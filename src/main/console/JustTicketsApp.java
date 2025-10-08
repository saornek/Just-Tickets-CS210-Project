package console;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Event;
import model.Customer;
import model.Organizer;

public class JustTicketsApp {
    private Scanner input;
    private Organizer organizer;
    private Customer attendee;
    private List<Event> allEvents;

    // EFFECTS: Runs the console app
    public JustTicketsApp() {
        runJustTickets();
    }

    // EFFECTS: main landing loop
    public void runJustTickets() {
        boolean keepGoing = true;
        input = new Scanner(System.in);
        allEvents = new ArrayList<>();

        while (keepGoing) {
            displayLanding();
            String command = input.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                keepGoing = false;
            } else if (command.equals("o")) {
                runOrganizer();
            } else if (command.equals("a")) {
                runAttendee();
            } else {
                System.out.println("Selection not valid...");
            }
        }

        System.out.println("\nGoodbye!");
    }

    // === ORGANIZER METHODS ===

    // MODIFIES: this
    // EFFECTS: run organizer flow
    private void runOrganizer() {
        System.out.print("\nEnter organizer name: ");
        String name = input.next();
        organizer = new Organizer(name);

        boolean keepGoing = true;
        while (keepGoing) {
            displayOrganizerMenu();
            String command = input.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                keepGoing = false;
            } else if (command.equals("c")) {
                createEvent();
            } else if (command.equals("v")) {
                viewMyEvents();
            } else if (command.equals("e")) {
                editEvent();
            } else {
                System.out.println("Invalid selection...");
            }
        }
    }

    // EFFECTS: creates a new event
    private void createEvent() {
        Event createdEvent;

        System.out.print("Event name: ");
        String name = input.next();
        System.out.print("Location: ");
        String location = input.next();
        System.out.print("Capacity: ");
        int capacity = input.nextInt();
        System.out.print("Ticket price: ");
        double price = input.nextDouble();

        organizer.createEvent(name, location, capacity, price);
        createdEvent = organizer.viewOrganizedEvents().get(organizer.viewOrganizedEvents().size() - 1);
        allEvents.add(createdEvent);

        System.out.println("Event created successfully!");
    }

    // EFFECTS: shows all organizer events
    private void viewMyEvents() {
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

    // MODIFIES: event
    // EFFECTS: lists events with numbers; pick one and edit it
    private void editEvent() {
        List<Event> list = organizer.viewOrganizedEvents();

        if (list.isEmpty()) {
            return;
        }

        // list with numbers
        System.out.println("\nSelect event to edit (0 to cancel):");
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ") " + list.get(i).toString());
        }
        System.out.print("Choice: ");

        if (readIntInRange(0, list.size()) == 0) {
            return;
        }

        Event e = list.get(readIntInRange(0, list.size()) - 1);

        System.out.print("New name: ");
        String name = input.next();
        System.out.print("New location: ");
        String location = input.next();
        System.out.print("New capacity: ");
        int capacity = input.nextInt();
        System.out.print("New price: ");
        double price = input.nextDouble();

        organizer.editEvent(e, name, location, capacity, price);
        System.out.println("Event updated successfully!");
    }


    // === ATTENDEE METHODS ===

    // EFFECTS: run attendee flow
    private void runAttendee() {
        System.out.print("\nEnter attendee name: ");
        String name = input.next();
        attendee = new Customer(name);

        boolean keepGoing = true;
        while (keepGoing) {
            displayAttendeeMenu();
            String command = input.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                keepGoing = false;
            } else if (command.equals("b")) {
                browseAndRegister();
            } else if (command.equals("v")) {
                viewMyRegistrations();
            } else {
                System.out.println("Invalid selection...");
            }
        }
    }
    
    // EFFECTS: displays all available events and allows registering by number
    private void browseAndRegister() {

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
        attendee.registerToEvent(allEvents.get(choice - 1));
        if (choice == 0) {
            System.out.println("Cancelled.");
            return;
        }
    }


    // EFFECTS: shows attendee’s registered events
    private void viewMyRegistrations() {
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
    
    // === DISPLAY USER OPTIONS HELPERS ===

    // EFFECTS: displays landing page
    private void displayLanding() {
        System.out.println("\n===Welcome to JustTickets!===");
        System.out.println("\to -> Organizer");
        System.out.println("\ta -> Attendee");
        System.out.println("\tq -> Quit");
        System.out.print("Select: ");
    }

    // EFFECTS: displays organizer menu
    private void displayOrganizerMenu() {
        System.out.println("\n===Organizer Menu===");
        System.out.println("\tc -> Create Event");
        System.out.println("\tv -> View My Events");
        System.out.println("\te -> Edit Event");
        System.out.println("\tq -> Back to Main");
        System.out.print("Select: ");
    }

    // EFFECTS: displays attendee menu
    private void displayAttendeeMenu() {
        System.out.println("\n===Attendee Menu===");
        System.out.println("\tb -> Browse Events");
        System.out.println("\tv -> View Registered Events");
        System.out.println("\tq -> Back to Main");
        System.out.print("Select: ");
    }

    // === HELPER FOR EVENT INPUT ===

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