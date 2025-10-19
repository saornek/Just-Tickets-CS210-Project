package persistence;

import model.Customer;
import model.Event;
import model.Organizer;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.io.IOException;

// Citation: Structure modeled after UBC CPSC 210 JsonSerializationDemo
public class JsonReaderTest {

    @Test
    public void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            reader.readOrganizer();
            fail("IOException expected");
        } catch (IOException e) {
            // expected
        }
    }

    @Test
    public void testReadOrganizerFromFile() {
        try {
            // ensure the JSON file exists (created by JsonWriter)
            JsonReader reader = new JsonReader("./data/testWriterOrganizer.json");
            Organizer organizer = reader.readOrganizer();

            assertEquals("Natasha Organizer", organizer.getName());
            assertEquals(2, organizer.viewOrganizedEvents().size());

            Event e1 = organizer.viewOrganizedEvents().get(0);
            Event e2 = organizer.viewOrganizedEvents().get(1);

            assertEquals("IKB", e1.getName());
            assertEquals("Tech Expo", e2.getName());
        } catch (IOException e) {
            fail("Could not read organizer JSON file");
        }
    }

    @Test
    public void testReadCustomerFromFile() {
        try {
            JsonReader reader = new JsonReader("./data/testWriterCustomer.json");
            Customer customer = reader.readCustomer();

            assertEquals("Bob Customer", customer.getName());
            assertEquals(2, customer.getRegisteredEvents().size());

            Event e1 = customer.getRegisteredEvents().get(0);
            Event e2 = customer.getRegisteredEvents().get(1);

            assertEquals("IKB", e1.getName());
            assertEquals("Tech Expo", e2.getName());
        } catch (IOException e) {
            fail("Could not read customer JSON file");
        }
    }
}
