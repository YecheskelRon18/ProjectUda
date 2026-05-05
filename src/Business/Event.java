package Business;

import java.util.Objects;

public class Event {
    private int id;
    private int day;
    private int guestCount;
    private Venue venue;
    private int requiredWaiters;
    private int minExperienceLevel;

    public Event(int id, int day, int guestCount, Venue venue, int requiredWaiters, int minExperienceLevel) {
        this.id = id;
        this.day = day;
        this.guestCount = guestCount;
        this.venue = venue;
        this.requiredWaiters = requiredWaiters;
        this.minExperienceLevel = minExperienceLevel;
    }

    public int getId() { return id; }
    public int getDay() { return day; }
    public int getGuestCount() { return guestCount; }
    public Venue getVenue() { return venue; }
    public int getRequiredWaiters() { return requiredWaiters; }
    public int getMinExperienceLevel() { return minExperienceLevel; }

    public boolean conflictsWith(Event other) {
        if (other == null) return false;
        // In the new schema, we assume 1 shift per day per venue if shift is missing,
        // or we just check if it's the same day and venue.
        return this.day == other.day && Objects.equals(this.venue, other.venue);
    }

    @Override
    public String toString() {
        return "Event{" + "id=" + id + ", day=" + day + ", guests=" + guestCount + ", venue=" + (venue != null ? venue.getName() : "null") + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Event event = (Event) o;
        return id == event.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
