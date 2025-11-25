package model;

import java.util.Calendar;
import java.util.Date;

// Citation: Modeled after UBC CPSC 210 Alarm System

/**
 * Represents a log event in the system.
 */
public class EventForLog {
    private static final int HASH_CONSTANT = 13;
    private Date dateLogged;
    private String description;

    // EFFECTS: creates an event with the given description and current timestamp
    public EventForLog(String description) {
        dateLogged = Calendar.getInstance().getTime();
        this.description = description;
    }

    // EFFECTS: returns date/time of this event
    public Date getDate() {
        return dateLogged;
    }

    // EFFECTS: returns description of this event
    public String getDescription() {
        return description;
    }

    @Override
    public boolean equals(Object other) {
        if (other == null) {
            return false;
        }

        if (other.getClass() != this.getClass()) {
            return false;
        }

        EventForLog otherEvent = (EventForLog) other;

        return (this.dateLogged.equals(otherEvent.dateLogged)
                && this.description.equals(otherEvent.description));
    }

    @Override
    public int hashCode() {
        return HASH_CONSTANT * dateLogged.hashCode() + description.hashCode();
    }

    @Override
    public String toString() {
        return dateLogged.toString() + "\n" + description;
    }
}
