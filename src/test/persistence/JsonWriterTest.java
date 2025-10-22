package persistence;

import model.Customer;
import model.Event;
import model.Organizer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class JsonWriterTest {

    private Organizer organizer1;
    private Organizer organizer2;
    private Customer customer1;
    private Customer customer2;

    @BeforeEach
    public void setup() {
        // organizers
        organizer1 = new Organizer("Natasha Organizer");
        organizer1.createEvent("IKB", "UBC", 500, 75.0);
        organizer1.createEvent("Tech Expo", "Vancouver", 300, 50.0);

        organizer2 = new Organizer("Steve Organizer");
        organizer2.createEvent("FreeFries", "Mcdonalds", 200, 20.0);
        organizer2.createEvent("FreeIceCream", "RiseandShine", 100, 15.0);

        // customers
        customer1 = new Customer("Bob Customer");
        Event ikb = new Event("IKB", "UBC", 500, 75.0);
        Event techExpo = new Event("Tech Expo", "Vancouver", 300, 50.0);
        customer1.registerToEvent(ikb);
        customer1.registerToEvent(techExpo);

        customer2 = new Customer("Alice Customer");
        Event fries = new Event("FreeFries", "Mcdonalds", 200, 20.0);
        Event ice = new Event("FreeIceCream", "RiseandShine", 100, 15.0);
        customer2.registerToEvent(fries);
        customer2.registerToEvent(ice);
    }

    @Test
    public void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("Expected FileNotFoundException");
        } catch (FileNotFoundException e) {
            // expected path
        }
    }

    @Test
    public void testWriteMultipleOrganizers() {
        try {
            String filename = "./data/testWriteOrganizers.json";
            JsonWriter writer = new JsonWriter(filename);
            writer.open();
            writer.writeOrganizers(Arrays.asList(organizer1, organizer2));
            writer.close();

            java.io.File file = new java.io.File(filename);
            assertTrue(file.exists());
            assertTrue(file.length() > 0);

            String actual = new String(Files.readAllBytes(Paths.get(filename)));

            assertFalse(actual.isEmpty());
            assertTrue(actual.contains("Natasha Organizer"));
            assertTrue(actual.contains("Steve Organizer"));

        } catch (IOException e) {
            fail("IOException should not have been thrown");
        }
    }

    @Test
    public void testWriteMultipleCustomers() {
        try {
            String filename = "./data/testWriteCustomers.json";
            JsonWriter writer = new JsonWriter(filename);
            writer.open();
            writer.writeCustomers(Arrays.asList(customer1, customer2));
            writer.close();

            java.io.File file = new java.io.File(filename);
            assertTrue(file.exists());
            assertTrue(file.length() > 0);

            String actual = new String(Files.readAllBytes(Paths.get(filename)));
            assertTrue(actual.contains("Bob Customer"));
            assertTrue(actual.contains("Alice Customer"));
            assertTrue(actual.contains("FreeFries"));
            assertTrue(actual.contains("Tech Expo"));

        } catch (IOException e) {
            fail("IOException should not have been thrown");
        }
    }

    @Test
    public void testWriteSingleOrganizer() {
        try {
            String filename = "./data/testWriteSingleOrganizer.json";
            JsonWriter writer = new JsonWriter(filename);
            writer.open();
            writer.write(organizer1);
            writer.close();

            java.io.File file = new java.io.File(filename);
            assertTrue(file.exists());
            assertTrue(file.length() > 0);

            String actual = new String(Files.readAllBytes(Paths.get(filename)));
            assertTrue(actual.contains("Natasha Organizer"));
            assertTrue(actual.contains("IKB"));
        } catch (IOException e) {
            fail("IOException should not have been thrown");
        }
    }

    @Test
    public void testWriteSingleCustomer() {
        try {
            String filename = "./data/testWriteSingleCustomer.json";
            JsonWriter writer = new JsonWriter(filename);
            writer.open();
            writer.write(customer1);
            writer.close();

            java.io.File file = new java.io.File(filename);
            assertTrue(file.exists());
            assertTrue(file.length() > 0);

            String actual = new String(Files.readAllBytes(Paths.get(filename)));
            assertTrue(actual.contains("Bob Customer"));
            assertTrue(actual.contains("IKB"));
        } catch (IOException e) {
            fail("IOException should not have been thrown");
        }
    }

    @Test
    public void testWriteEmptyOrganizerList() {
        try {
            String filename = "./data/testWriteEmptyOrganizers.json";
            JsonWriter writer = new JsonWriter(filename);
            writer.open();
            writer.writeOrganizers(Collections.emptyList());
            writer.close();

            String actual = new String(Files.readAllBytes(Paths.get(filename)));
            // The output should be an empty JSON array: []
            assertEquals("[]", actual.trim());
        } catch (IOException e) {
            fail("IOException should not have been thrown");
        }
    }

    @Test
    public void testWriteEmptyCustomerList() {
        try {
            String filename = "./data/testWriteEmptyCustomers.json";
            JsonWriter writer = new JsonWriter(filename);
            writer.open();
            writer.writeCustomers(Collections.emptyList());
            writer.close();

            String actual = new String(Files.readAllBytes(Paths.get(filename)));
            // The output should be an empty JSON array: []
            assertEquals("[]", actual.trim());
        } catch (IOException e) {
            fail("IOException should not have been thrown");
        }
    }

}
