# JustTickets
_A Java event ticketing manager for organizers and customer_

## Project Proposal
**What will the application do?**  
JustTickets is a Java desktop application for creating events, and selling/buying tickets. 
In Organizer mode, users can create events _(name, date/time, venue, capacity, seating mode: General Admission or Section Seats)_, set price tiers, release/cancel tickets, and view sales summaries. 
In Buyer mode, users can browse events, select tickets, confirm a purchase/reservation, and later view their purchased tickets.

**Who will use it?**
* Student clubs and small venues who need a easy and non-complicated ticket manager.
* Attendees who want to discover events and hold/purchase tickets.

**Why is this project of interest to me?**\
I was inpired by Ticketmaster, and wanting to improve it. I don't like how Ticketmaster offers a hard experience to users. This project gives me the chance to re-imagine ticketing in a way that that is more user‑friendly and supportive of smaller communities.

### User Stories

**As an Organizer, I want to**
* Log in using my credentials, so that I can access my dashboard,
* Create new events by entering details such as name, location, capacity, and price so that attendees can register for them.
* Edit existing event details, so I can update information.
* Cancel an event, so that it's no longer available for registration.
* View all my created events so that I can see what's currently active.
* Sign out in a secure way.
* I want to save all events I have created to file so that I can access them the next time I use the application.

**As an Attendee, I want to**
* Log in using my credentials, so that I can view and register events.
* Browse all available events.
* Filter through organizer, so that I can find events I'm interested in.
* Register for an event, so I can secure my spot before capacity is full.
* See my registered events, so I can track which ones I've signed up for.
* Unregister from an event, so that I can cancel my attendance if I change my plans.
* Sign out in a secure way.
* I want to load previously registered events from file so that I can resume from where I left off.

# References

* The structure of the `JustTickets` console application was inspired by the `TellerApp` example from the UBC's CPSC 210 course. The `TellerApp` provided a clear model for implementing a simple console driven interface using Java's `Scanner` class, which guided the development of this project's user interaction flow.