package Business;

public class Event {
    private final int eventId;
    private final int day;
    private final int venueId;
    private final int guestCount;
    private final int workersNeeded;

    public Event(int eventId, int day, int venueId, int guestCount, int workersNeeded) {
        this.eventId = eventId;
        this.day = day;
        this.venueId = venueId;
        this.guestCount = guestCount;
        this.workersNeeded = workersNeeded;
    }


    public int getEventId() { return this.eventId; }
    public int getDay() { return this.day; }
    public Integer getVenueId() { return this.venueId; }
    public int getGuestCount() { return this.guestCount; }
    public int getWorkersNeeded() { return this.workersNeeded; }
}

