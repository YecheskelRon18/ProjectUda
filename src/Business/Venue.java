package Business;

public class Venue {
    private final int venueId;
    private final String name;
    private final int capacity;

    public Venue(int venueId, String name, int capacity) {
        this.venueId = venueId;
        this.name = name;
        this.capacity = capacity;
    }

    public int getVenueId() { return venueId; }
    public String getName() { return name; }
    public int getCapacity() { return capacity; }
}

