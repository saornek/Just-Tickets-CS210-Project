package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class OrganizerTest {
    private Organizer organizer;
    private Event exampleEvent;
    private ArrayList<Event> orgEventList;


    @BeforeEach
    public void setup() {
        organizer = new Organizer("Kowalski");
        exampleEvent = new Event("Event", "UBC", 1, 0.0);
        orgEventList = new ArrayList<Event>();

        organizer.createEvent("Event", "UBC", 1, 0.0); // Creat an example event to use in all situations.
        orgEventList.add(exampleEvent); // Copy of the created example event. For Tests.

        assertEquals("Kowalski", organizer.getName()); // Test of working constructor.
    }

    @Test
    public void testConstructor() {
        Organizer testOrganizer = new Organizer("Bob");
        assertEquals("Bob", testOrganizer.getName());
    }

    @Test
    public void testCreateEvents() {
        Event newEvent;
        assertEquals(orgEventList.get(0).getName(), organizer.viewOrganizedEvents().get(0).getName());
        
        organizer.createEvent("Events", "Downtown", 1, 0.0);
        newEvent = new Event("Events", "Downtown", 1, 0.0); 
        orgEventList.add(newEvent);
        
        assertEquals(orgEventList.get(1).getName(), organizer.viewOrganizedEvents().get(1).getName());
    }

    @Test
    public void testCreateMultipleEvents() {        
        Event newEvent = new Event("Events", "Downtown", 1, 0.0);
        Event partyEvent = new Event("Party", "Pub", 30, 5.51);

        assertEquals(orgEventList.get(0).getName(), organizer.viewOrganizedEvents().get(0).getName());
        organizer.createEvent("Events", "Downtown", 1, 0.0);
        organizer.createEvent("Party", "Pub", 30, 5.51);
        orgEventList.add(newEvent);
        orgEventList.add(partyEvent);
        assertEquals(3, organizer.viewOrganizedEvents().size());
        assertEquals(orgEventList.size(), organizer.viewOrganizedEvents().size());
        assertEquals(orgEventList.get(0).getName(), organizer.viewOrganizedEvents().get(0).getName());
        assertEquals(orgEventList.get(1).getName(), organizer.viewOrganizedEvents().get(1).getName());
        assertEquals(orgEventList.get(2).getName(), organizer.viewOrganizedEvents().get(2).getName());
    }

    @Test
    public void testEditEvent() {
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
    public void testEditEventReverse() {
        assertEquals("Event", exampleEvent.getName());
        assertEquals("UBC", exampleEvent.getEventLocation());
        assertEquals(1, exampleEvent.getCapacity());
        assertEquals(0.0, exampleEvent.getTicketPrice());

        organizer.editEvent(exampleEvent, "Event", "UBC", 100, 50.1);

        assertEquals("Event", exampleEvent.getName());
        assertEquals("UBC", exampleEvent.getEventLocation());
        assertEquals(100, exampleEvent.getCapacity());
        assertEquals(50.1, exampleEvent.getTicketPrice());
    }

    @Test
    public void testCancelEvent() {
        assertEquals(orgEventList.size(), organizer.viewOrganizedEvents().size());

        organizer.cancelEvent(organizer.viewOrganizedEvents().get(0));
        orgEventList.remove(exampleEvent);
        assertEquals(orgEventList.size(), organizer.viewOrganizedEvents().size());
        assertEquals(0, organizer.viewOrganizedEvents().size());
    }

    @Test
    public void testCancelOneEvent() {
        Event newEvent = new Event("Events", "Downtown", 1, 0.0);
        Event newEvent1 = new Event("Event 2", "Airport", 1, 0.0);

        organizer.createEvent("Events", "Downtown", 1, 0.0);
        organizer.createEvent("Event 2", "Airport", 1, 0.0);
        orgEventList.add(newEvent);
        orgEventList.add(newEvent1);
        assertEquals(orgEventList.size(), organizer.viewOrganizedEvents().size());

        organizer.cancelEvent(organizer.viewOrganizedEvents().get(0));
        organizer.cancelEvent(organizer.viewOrganizedEvents().get(1));
        orgEventList.remove(exampleEvent);
        orgEventList.remove(newEvent1);
        assertEquals(orgEventList.size(), organizer.viewOrganizedEvents().size());
        assertEquals(1, organizer.viewOrganizedEvents().size());
        assertEquals(orgEventList.get(0).getName(), organizer.viewOrganizedEvents().get(0).getName());
    }

    @Test
    public void testGetNameAndGetID() {
        assertEquals("Kowalski", organizer.getName());
        assertNotNull(organizer.getID());
    }

    @Test
    public void testCreateEventAndViewOrganizedEvents() {
        Organizer newOrg = new Organizer("TestOrg");
        assertTrue(newOrg.viewOrganizedEvents().isEmpty());

        newOrg.createEvent("TestEvent", "TestLocation", 10, 5.0);
        assertEquals(1, newOrg.viewOrganizedEvents().size());
        assertEquals("TestEvent", newOrg.viewOrganizedEvents().get(0).getName());
    }

    @Test
    public void testCancelEventRepeatedly() {
        Organizer org = new Organizer("RepeatCancel");
        org.createEvent("E1", "Loc1", 10, 1.0);
        Event e1 = org.viewOrganizedEvents().get(0);

        org.cancelEvent(e1);
        assertTrue(org.viewOrganizedEvents().isEmpty());

        org.cancelEvent(e1);
        assertTrue(org.viewOrganizedEvents().isEmpty());
    }

    @Test
    public void testToJson() {
        organizer.createEvent("Concert", "Stadium", 100, 20.0);
        JSONObject json = organizer.toJson();

        assertEquals("Kowalski", json.getString("organizerName"));
        assertNotNull(json.getString("userID"));

        JSONArray createdEvents = json.getJSONArray("createdEvents");
        assertTrue(createdEvents.length() >= 1);

        JSONObject firstEventJson = createdEvents.getJSONObject(0);
        assertEquals("Event", firstEventJson.getString("eventName")); // from setup()
    }
}
