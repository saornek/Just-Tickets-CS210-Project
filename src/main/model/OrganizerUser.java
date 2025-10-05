package model;

public class OrganizerUser implements User {
    private Organizer organizer;

    public OrganizerUser(Organizer organizer) {
        this.organizer = organizer;
    }

    @Override
    public String getName() {
        return organizer.getName();
    }

    @Override
    public String getRole() {
        return "Organizer";
    }

    public Organizer getOrganizer() {
        return organizer;
    }
}

