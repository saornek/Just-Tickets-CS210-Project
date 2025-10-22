package persistence;

import model.Organizer;
import model.Customer;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.List;

// Citation: Based on UBC CPSC 210 JsonSerializationDemo with extensions for multiple customers and organizers

// Represents a writer that writes JSON representation 
// of Organizer and Customer to file
public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    // EFFECTS: constructs writer to write to destination file
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file cannot be opened
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of a single Organizer to file
    public void write(Organizer organizer) {
        JSONObject json = organizer.toJson();
        saveToFile(json.toString(TAB));
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of a single Customer to file
    public void write(Customer customer) {
        JSONObject json = customer.toJson();
        saveToFile(json.toString(TAB));
    }

    // MODIFIES: this
    // EFFECTS: writes JSON array of multiple organizers to file
    public void writeOrganizers(List<Organizer> organizers) {
        JSONArray jsonArray = new JSONArray();
        for (Organizer o : organizers) {
            jsonArray.put(o.toJson());
        }
        saveToFile(jsonArray.toString(TAB));
    }

    // MODIFIES: this
    // EFFECTS: writes JSON array of multiple customers to file
    public void writeCustomers(List<Customer> customers) {
        JSONArray jsonArray = new JSONArray();
        for (Customer c : customers) {
            jsonArray.put(c.toJson());
        }
        saveToFile(jsonArray.toString(TAB));
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        writer.close();
    }

    // MODIFIES: this
    // EFFECTS: saves string to file
    private void saveToFile(String json) {
        writer.print(json);
    }
}
