package persistence;

import model.Customer;
import model.Event;
import model.Organizer;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.io.IOException;

// Citation: Structure modeled after UBC CPSC 210 JsonSerializationDemo

public class JsonWriterTest {

    private Organizer organizer;
    private Customer customer;

    @BeforeEach
    public void setup() {
        organizer = new Organizer("Natasha Organizer");
        organizer.createEvent("IKB", "UBC", 500, 75.0);
        organizer.createEvent("Tech Expo", "Vancouver", 300, 50.0);

        customer = new Customer("Bob Customer");
        Event event1 = new Event("IKB", "UBC", 500, 75.0);
        Event event2 = new Event("Tech Expo", "Vancouver", 300, 50.0);
        customer.registerToEvent(event1);
        customer.registerToEvent(event2);
    }

    @Test
    public void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("Expected FileNotFoundException");
        } catch (FileNotFoundException e) {
            // expected
        }
    }

    @Test
    public void testWriteOrganizerToFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/testWriterOrganizer.json");
            writer.open();
            writer.write(organizer);
            writer.close();

            // Check that file exists and has content
            java.io.File file = new java.io.File("./data/testWriterOrganizer.json");
            assertTrue(file.exists());
            assertTrue(file.length() > 0);
        } catch (IOException e) {
            fail("IOException should not have been thrown");
        }
    }

    @Test
    public void testWriteCustomerToFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/testWriterCustomer.json");
            writer.open();
            writer.write(customer);
            writer.close();

            java.io.File file = new java.io.File("./data/testWriterCustomer.json");
            assertTrue(file.exists());
            assertTrue(file.length() > 0);
        } catch (IOException e) {
            fail("IOException should not have been thrown");
        }
    }
}
