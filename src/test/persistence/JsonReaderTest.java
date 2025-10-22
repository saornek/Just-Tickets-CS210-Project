package persistence;

import model.Customer;
import model.Organizer;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JsonReaderTest {

    private JsonReader reader;

    @Test
    public void testReadOrganizersFileNotFound() {
        reader = new JsonReader("./data/nonexistent.json");
        assertThrows(IOException.class, () -> reader.readOrganizers());
    }

    @Test
    public void testReadCustomersFileNotFound() {
        reader = new JsonReader("./data/nonexistent.json");
        assertThrows(IOException.class, () -> reader.readCustomers());
    }

    @Test
    public void testReadOrganizersWithEvents() throws IOException {
        String jsonContent = "[" 
                            + "{" 
                            + "\"organizerName\": \"OrgWithEvents\","
                            + "\"createdEvents\": ["
                            + "{"
                            + "\"eventName\": \"Event1\","
                            + "\"eventLocation\": \"Loc1\","
                            + "\"eventCapacity\": 100,"
                            + "\"ticketPrice\": 10.5"
                            + "}"
                            + "]"
                            + "}"
                            + "]";
        String path = "./data/testOrganizersWithEvents.json";
        Files.writeString(Paths.get(path), jsonContent);

        reader = new JsonReader(path);
        List<Organizer> organizers = reader.readOrganizers();

        assertEquals(1, organizers.size());
        Organizer org = organizers.get(0);
        assertEquals("OrgWithEvents", org.getName());
        assertEquals(1, org.viewOrganizedEvents().size());
        assertEquals("Event1", org.viewOrganizedEvents().get(0).getName());

        Files.deleteIfExists(Paths.get(path));
    }

    @Test
    public void testReadCustomersWithEvents() throws IOException {
        String jsonContent = "["
                + "{"
                + "\"customerName\": \"CustWithEvents\","
                + "\"registeredEvents\": ["
                + "{"
                + "\"eventName\": \"EventA\","
                + "\"eventLocation\": \"LocA\","
                + "\"eventCapacity\": 150,"
                + "\"ticketPrice\": 20.0"
                + "}"
                + "]"
                + "}"
                + "]";
        String path = "./data/testCustomersWithEvents.json";
        Files.writeString(Paths.get(path), jsonContent);

        reader = new JsonReader(path);
        List<Customer> customers = reader.readCustomers();

        assertEquals(1, customers.size());
        Customer cust = customers.get(0);
        assertEquals("CustWithEvents", cust.getName());
        assertEquals(1, cust.getRegisteredEvents().size());
        assertEquals("EventA", cust.getRegisteredEvents().get(0).getName());

        Files.deleteIfExists(Paths.get(path));
    }

    @Test
    public void testReadEmptyOrganizers() throws IOException {
        String jsonContent = "[]";
        String path = "./data/testEmptyOrganizers.json";
        Files.writeString(Paths.get(path), jsonContent);

        reader = new JsonReader(path);
        List<Organizer> organizers = reader.readOrganizers();

        assertTrue(organizers.isEmpty());

        Files.deleteIfExists(Paths.get(path));
    }

    @Test
    public void testReadEmptyCustomers() throws IOException {
        String jsonContent = "[]";
        String path = "./data/testEmptyCustomers.json";
        Files.writeString(Paths.get(path), jsonContent);

        reader = new JsonReader(path);
        List<Customer> customers = reader.readCustomers();

        assertTrue(customers.isEmpty());

        Files.deleteIfExists(Paths.get(path));
    }

}
