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

## User Stories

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

## Instructions for End User

* You can view the panel that displays the Xs that have already been added to the Y by clicking “Organizer Login” on the main landing screen, entering the name of an existing organizer, and then selecting “View My Events.” This panel shows all events (Xs) that have already been created for that organizer (Y).

* You can generate the first required action related to the user story “adding multiple Xs to a Y” by clicking “Create Event” in the Organizer Menu. Then, fill in the event details (name, location, capacity, and ticket price) and confirm by pressing OK. This creates and adds a new event (X) to the selected organizer (Y).

* You can generate the second required action related to the user story “adding multiple Xs to a Y” by clicking “Edit Event” in the Organizer Menu. Choose one of the organizer’s existing events from the list and update its details. Alternatively, an attendee can register for multiple events by selecting “Browse & Register” in the Attendee Menu.

* You can locate my visual component by observing the splash screen that appears when the application launches. It displays the JustTickets logo before the main GUI loads. 

* You can save the state of my application by clicking “Save Data” on the main landing screen. This will store all current organizers, customers, and events into JSON files located in the ./data/ directory.

* You can reload the state of my application by clicking “Load Data” on the main landing screen. This will restore all previously saved organizers, customers, and events from the JSON files into the program.

## Phase 4: Task 2

**Sample event log from a run:**

```bash
Tue Nov 25 15:37:09 PST 2025
Organizer Natasha created event: FreeIceCream

Tue Nov 25 15:37:19 PST 2025
Organizer Natasha edited event: FreeIceCream

Tue Nov 25 15:37:41 PST 2025
Organizer Bob created event: Fries

Tue Nov 25 15:37:54 PST 2025
Organizer Bob created event: Test

Tue Nov 25 15:38:04 PST 2025
Customer Charlie registered for event: FreeIceCream

Tue Nov 25 15:38:18 PST 2025
Customer SpongeBob registered for event: FreeIceCream

Tue Nov 25 15:38:21 PST 2025
Customer SpongeBob registered for event: Fries

Tue Nov 25 15:38:24 PST 2025
Customer SpongeBob registered for event: Test
```

## Phase 4: Task 3
If I had more time, I would improve the overall structure of the design by reorganizing some of the main classes. One change would be converting `Event` into an abstract class and then creating specific subclasses such as `SportsEvent`, `ConcertEvent`, or `ClubEvent`. This would allow category-specific behaviour to live in the appropriate subclass while keeping shared attributes and logic in one place. I would also consider introducing a common interface or abstract class for both `Customer` and `Organizer`, since they share several fundamental properties. This would reduce duplication and create a more consistent hierarchy.

Another refactoring I would apply is restructuring event update flows using a cleaner pattern—most likely an Observer-like mechanism. At the moment, the responsibility for updating organizers, customers, and global event lists is handled directly by JustTicketsGUI. If I had more time, I would separate UI logic from data propagation using a proper event-notification structure. This would improve cohesion, reduce coupling between the GUI and model classes, and make the system more robust when editing or cancelling events.

# References

* The structure of the `JustTickets` console application was inspired by the `TellerApp` example from the UBC's CPSC 210 course. The `TellerApp` provided a clear model for implementing a simple console driven interface using Java's `Scanner` class, which guided the development of this project's user interaction flow.