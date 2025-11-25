package model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

// Citation: Modeled after UBC CPSC 210 Alarm System

/**
 * Represents a log of events in the system.
 * Singleton pattern: only one EventLog exists.
 */
public class EventLog implements Iterable<EventForLog> {
    // the only EventLog in the system (Singleton)
    private static EventLog theLog;
    private Collection<EventForLog> events;

    // EFFECTS: constructs an empty event log
    // (private: prevents external construction)
    private EventLog() {
        events = new ArrayList<>();
    }

    // EFFECTS: returns the singleton instance of EventLog
    public static EventLog getInstance() {
        if (theLog == null) {
            theLog = new EventLog();
        }
        return theLog;
    }

    // MODIFIES: this
    // EFFECTS: adds an event to the event log
    public void logEvent(EventForLog e) {
        events.add(e);
    }

    // MODIFIES: this
    // EFFECTS: clears the event log and logs that it was cleared
    public void clear() {
        events.clear();
        logEvent(new EventForLog("Event log cleared."));
    }

    @Override
    public Iterator<EventForLog> iterator() {
        return events.iterator();
    }
}
