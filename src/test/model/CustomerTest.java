package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CustomerTest {
    private Customer exampleCustomer;
    private Event exampleEvent;
    private ArrayList<Event> registeredEventsList;


    @BeforeEach
    public void setup() {
        exampleCustomer = new Customer("Private");
        exampleEvent = new Event("Event", "UBC", 1, 0.0);
        registeredEventsList = new ArrayList<Event>();
        assertEquals("Private", exampleCustomer.getName());
    }

    @Test
    public void testRegisterEvent() {
        assertEquals(registeredEventsList, exampleCustomer.getRegisteredEvents());
        exampleCustomer.registerToEvent(exampleEvent);
        registeredEventsList.add(exampleEvent);
        assertEquals(registeredEventsList, exampleCustomer.getRegisteredEvents());
    }

    @Test
    public void testRegisterMultipleEvents() {
        Event newEvent = new Event("Events", "Downtown", 1, 0.0); 

        exampleCustomer.registerToEvent(exampleEvent);
        exampleCustomer.registerToEvent(newEvent);
        registeredEventsList.add(exampleEvent);
        registeredEventsList.add(newEvent);
        assertEquals(registeredEventsList, exampleCustomer.getRegisteredEvents());
    }

    @Test
    public void testUnregisterEvent() {
        exampleCustomer.registerToEvent(exampleEvent);
        registeredEventsList.add(exampleEvent);
        assertEquals(registeredEventsList, exampleCustomer.getRegisteredEvents());

        exampleCustomer.unregisterFromEvent(exampleEvent);
        registeredEventsList.remove(exampleEvent);
        assertEquals(registeredEventsList, exampleCustomer.getRegisteredEvents());
    }

    @Test
    public void testunRegisterMultipleEvents() {
        Event newEvent = new Event("Events", "Downtown", 1, 0.0); 

        exampleCustomer.registerToEvent(exampleEvent);
        exampleCustomer.registerToEvent(newEvent);
        registeredEventsList.add(exampleEvent);
        registeredEventsList.add(newEvent);
        assertEquals(registeredEventsList, exampleCustomer.getRegisteredEvents());

        exampleCustomer.unregisterFromEvent(exampleEvent);
        exampleCustomer.unregisterFromEvent(newEvent);
        registeredEventsList.remove(exampleEvent);
        registeredEventsList.remove(newEvent);
        assertEquals(registeredEventsList, exampleCustomer.getRegisteredEvents());
    } 
}
