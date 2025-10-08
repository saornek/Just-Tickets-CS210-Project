package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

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
}