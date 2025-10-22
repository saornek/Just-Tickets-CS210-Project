package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EventTest {
    private Event testEvent;
    private Customer customer;
    private ArrayList<Customer> customerList;

    @BeforeEach
    public void setup() {
        testEvent = new Event("Welcome", "UBC", 1, 0.0);
        customer = new Customer("Kowalski");
        customerList = new ArrayList<Customer>();
        assertEquals("Welcome", testEvent.getName());

    }

    @Test
    public void testSetEventName() {
        assertEquals("Welcome", testEvent.getName());
        testEvent.setEventName("Welcome Event!");
        assertEquals("Welcome Event!", testEvent.getName());
    }

    @Test
    public void testSetEventName1() {
        assertEquals("Welcome", testEvent.getName());
        testEvent.setEventName("Welcome Event");
        assertEquals("Welcome Event", testEvent.getName());
        testEvent.setEventName("Welcome Event!");
        assertEquals("Welcome Event!", testEvent.getName());
    }

    @Test
    public void testSetEventLocation() {
        assertEquals("UBC", testEvent.getEventLocation());
        testEvent.setEventLocation("Nitobe Garden");
        assertEquals("Nitobe Garden", testEvent.getEventLocation());
    }

    @Test
    public void testSetEventLocation1() {
        testEvent.setEventLocation("Nitobe Garden");
        assertEquals("Nitobe Garden", testEvent.getEventLocation());
        testEvent.setEventLocation("IKB");
        assertEquals("IKB", testEvent.getEventLocation());
    }

    @Test
    public void testChangeCapacity() {
        assertEquals(1, testEvent.getCapacity());
        testEvent.setCapacity(10);
        assertEquals(10, testEvent.getCapacity());
    }

    @Test
    public void testChangeCapacity1() {
        testEvent.setCapacity(10);
        assertEquals(10, testEvent.getCapacity());
        testEvent.setCapacity(0);
        assertEquals(0, testEvent.getCapacity());
        testEvent.setCapacity(100);
        assertEquals(100, testEvent.getCapacity());
    }

    @Test
    public void testRegisterCustomer() {
        assertEquals(customerList, testEvent.getCustomers());
        testEvent.registerCustomer(customer);
        customerList.add(customer);
        assertEquals(customerList, testEvent.getCustomers());
    }

    @Test
    public void testRegisterCustomer1() {
        Customer customer1 = new Customer("Private");
        assertEquals(0, testEvent.getTicketsSold());
        assertEquals(customerList, testEvent.getCustomers());
        testEvent.registerCustomer(customer);
        testEvent.registerCustomer(customer1);
        customerList.add(customer);
        customerList.add(customer1);
        assertEquals(2, testEvent.getTicketsSold());
        assertEquals(customerList, testEvent.getCustomers());
    }

    @Test
    public void testUnregisterCustomer() {
        assertEquals(customerList, testEvent.getCustomers());
        testEvent.unregisterCustomer(customer);
        customerList.remove(customer);
        assertEquals(customerList, testEvent.getCustomers());
    }

    @Test
    public void testUnregisterCustomer1() {
        Customer customer1 = new Customer("Private");
        Customer customer2 = new Customer("Gloria");

        testEvent.registerCustomer(customer);
        testEvent.registerCustomer(customer1);
        testEvent.registerCustomer(customer2);

        customerList.add(customer);
        customerList.add(customer1);
        customerList.add(customer2);

        assertEquals(3, testEvent.getTicketsSold());
        assertEquals(customerList, testEvent.getCustomers());

        testEvent.unregisterCustomer(customer);
        testEvent.unregisterCustomer(customer1);
        customerList.remove(customer);
        customerList.remove(customer1);
        assertEquals(1, testEvent.getTicketsSold());
        assertEquals(customerList, testEvent.getCustomers());
    }

    @Test
    public void testStatusOneCap() {
        Customer customer = new Customer("Private");

        assertTrue(testEvent.getStatus());
        testEvent.registerCustomer(customer);
        assertFalse(testEvent.getStatus());
    }

    @Test
    public void testStatusMultipleCap() {
        Customer customer = new Customer("Private");
        Customer customer1 = new Customer("Private");
        Customer customer2 = new Customer("Private");
        Customer customer3 = new Customer("Private");

        testEvent.registerCustomer(customer);
        assertEquals(false, testEvent.getStatus());
        testEvent.setCapacity(4);
        assertTrue(testEvent.getStatus());
        testEvent.registerCustomer(customer1);
        testEvent.registerCustomer(customer2);
        testEvent.registerCustomer(customer3);
        assertEquals(4, testEvent.getTicketsSold());
        assertEquals(false, testEvent.getStatus());
    }

    @Test
    public void testSetTicketPrice() {
        assertEquals(0.0, testEvent.getTicketPrice());
        testEvent.setTicketPrice(1);
        assertEquals(1.0, testEvent.getTicketPrice());
    }

    @Test
    public void testSetTicketPrice1() {
        testEvent.setTicketPrice(1);
        assertEquals(1.0, testEvent.getTicketPrice());
        testEvent.setTicketPrice(0);
        assertEquals(0.0, testEvent.getTicketPrice());
    }

    @Test
    public void testRegisterAndUnregisterAllCustomers() {
        Customer c2 = new Customer("Alice");
        Customer c3 = new Customer("Bob");
        testEvent.setCapacity(3);

        testEvent.registerCustomer(customer);
        testEvent.registerCustomer(c2);
        testEvent.registerCustomer(c3);

        assertEquals(3, testEvent.getTicketsSold());

        testEvent.unregisterCustomer(customer);
        testEvent.unregisterCustomer(c2);
        testEvent.unregisterCustomer(c3);

        assertEquals(0, testEvent.getTicketsSold());
        assertTrue(testEvent.getCustomers().isEmpty());
    }

    @Test
    public void testUnregisterCustomerNotInList() {
        // Try removing customer not registered yet
        assertEquals(0, testEvent.getTicketsSold());
        testEvent.unregisterCustomer(customer);
        assertEquals(0, testEvent.getTicketsSold());
        assertEquals(new ArrayList<Customer>(), testEvent.getCustomers());
    }

    @Test
    public void testCapacityBoundaryAfterMultipleChanges() {
        testEvent.setCapacity(2);
        testEvent.registerCustomer(customer);
        Customer c2 = new Customer("Alice");
        testEvent.registerCustomer(c2);

        assertFalse(testEvent.getStatus());

        testEvent.setCapacity(3);
        assertTrue(testEvent.getStatus());

        Customer c3 = new Customer("Bob");
        testEvent.registerCustomer(c3);
        assertFalse(testEvent.getStatus());
    }

    @Test
    public void testToString() {
        String expected = "Welcome @ UBC (Capacity: 1, Price: $0.00)";
        assertEquals(expected, testEvent.toString());

        testEvent.setEventName("Gala");
        testEvent.setEventLocation("Forum");
        testEvent.setCapacity(100);
        testEvent.setTicketPrice(25.5);
        expected = "Gala @ Forum (Capacity: 100, Price: $25.50)";
        assertEquals(expected, testEvent.toString());
    }

    @Test
    public void testToJson() {
        testEvent.registerCustomer(customer);
        JSONObject json = testEvent.toJson();

        assertEquals("Welcome", json.getString("eventName"));
        assertEquals("UBC", json.getString("eventLocation"));
        assertEquals(1, json.getInt("eventCapacity"));
        assertEquals(0.0, json.getDouble("ticketPrice"));

        JSONArray registeredCustomers = json.getJSONArray("registeredCustomers");
        assertEquals(1, registeredCustomers.length());
        assertEquals("Kowalski", registeredCustomers.getString(0));
    }
}