package Business;

import java.util.*;

public class BusinessContext {
    private List<Waiter> waiters;
    private List<Event> events;
    private List<Venue> venues;

    public BusinessContext(List<Waiter> waiters, List<Event> events, List<Venue> venues) {
        this.waiters = waiters != null ? new ArrayList<>(waiters) : new ArrayList<>();
        this.events = events != null ? new ArrayList<>(events) : new ArrayList<>();
        this.venues = venues != null ? new ArrayList<>(venues) : new ArrayList<>();
    }

    public BusinessContext() {
        this.waiters = new ArrayList<>();
        this.events = new ArrayList<>();
        this.venues = new ArrayList<>();
    }

    public List<Waiter> getWaiters() { return waiters; }
    public List<Event> getEvents() { return events; }
    public List<Venue> getVenues() { return venues; }

    public Waiter getWaiterById(int id) {
        for (Waiter w : waiters) { if (w.getId() == id) return w; }
        return null;
    }

    public Event getEventById(int id) {
        for (Event e : events) { if (e.getId() == id) return e; }
        return null;
    }

    public Venue getVenueById(int id) {
        for (Venue v : venues) { if (v.getId() == id) return v; }
        return null;
    }

    public int getNumberOfWaiters() { return waiters.size(); }
    public int getNumberOfEvents() { return events.size(); }

    public void addWaiter(Waiter w) { waiters.add(w); }
    public void addEvent(Event e) { events.add(e); }
    public void addVenue(Venue v) { venues.add(v); }

    public void clearAll() {
        waiters.clear();
        events.clear();
        venues.clear();
    }
}
