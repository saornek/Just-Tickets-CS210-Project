package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class OrganizerTest {
    private Organizer organizer;
    private Event exampleEvent;
    private ArrayList<Event> orgEventList;


    @BeforeEach
    public void setup(){
        organizer = new Organizer("Kowalski");
        exampleEvent = new Event("Event", "UBC", 1, 0.0);
        orgEventList = new ArrayList<Event>();
        orgEventList.add(exampleEvent);
    }

    @Test
    public void testCreateEvent() {       
        Event newEvent = new Event("Events", "Downtown", 1, 0.0); 
    
        assertEquals("Event", newEvent.getName());
        assertEquals(orgEventList, organizer.viewOrganizedEvents());
        orgEventList.add(newEvent);
        assertEquals(orgEventList, organizer.viewOrganizedEvents());
    }

    @Test
    public void testCreateMultipleEvents() {        
        Event newEvent = new Event("Events", "Downtown", 1, 0.0);

        assertEquals(orgEventList, organizer.viewOrganizedEvents());
        orgEventList.add(newEvent);
        orgEventList.add(exampleEvent);
        assertEquals(orgEventList, organizer.viewOrganizedEvents());
    }

    @Test
    public void testEditEvent(){
        assertEquals("Event", exampleEvent.getName());
        assertEquals("UBC", exampleEvent.getEventLocation());
        assertEquals(1, exampleEvent.getCapacity());
        assertEquals(0.0, exampleEvent.getTicketPrice());

        organizer.editEvent(exampleEvent, "Events", "Downtown", 1, 0.0);

        assertEquals("Events", exampleEvent.getName());
        assertEquals("Downtown", exampleEvent.getEventLocation());
        assertEquals(1, exampleEvent.getCapacity());
        assertEquals(0.0, exampleEvent.getTicketPrice());
    }

    @Test
    public void testEditEventReverse (){
        Event newEvent = new Event("Events", "Downtown", 50, 100.56);

        assertEquals("Event", newEvent.getName());
        assertEquals("UBC", newEvent.getEventLocation());
        assertEquals(50, newEvent.getCapacity());
        assertEquals(100.56, newEvent.getTicketPrice());

        organizer.editEvent(exampleEvent, "Events", "Downtown", 1, 0.0);

        assertEquals("Events", newEvent.getName());
        assertEquals("Downtown", newEvent.getEventLocation());
        assertEquals(1, newEvent.getCapacity());
        assertEquals(0.0, newEvent.getTicketPrice());
    }

    @Test
    public void testCancelEvent(){
        assertEquals("Event", exampleEvent.getName());
        assertEquals(orgEventList, organizer.viewOrganizedEvents());

        organizer.cancelEvent(exampleEvent);
        exampleEvent = null;
        orgEventList.remove(exampleEvent);
        assertEquals(null, exampleEvent.getName());
        assertEquals(orgEventList, organizer.viewOrganizedEvents());
    }

    @Test
    public void testCancelOneEvent(){
        Event newEvent = new Event("Events", "Downtown", 1, 0.0);
        Event newEvent1 = new Event("Event 2", "Airport", 1, 0.0);

        organizer.createEvent("Events", "Downtown", 1, 0.0);
        organizer.createEvent("Event 2", "Airport", 1, 0.0);
        orgEventList.add(newEvent);
        orgEventList.add(newEvent1);
        assertEquals(orgEventList, organizer.viewOrganizedEvents());

        organizer.cancelEvent(newEvent1);
        organizer.cancelEvent(exampleEvent);
        exampleEvent = null;
        newEvent1 = null;
        orgEventList.remove(exampleEvent);
        orgEventList.remove(newEvent1);
        assertEquals(orgEventList, organizer.viewOrganizedEvents());
    }
}
