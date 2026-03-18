package Business;

import java.util.*;

public class BusinessContext {
    private final Map<Integer, Event> eventsById = new HashMap<>();
    private final Map<Integer, Waiter> waitersById = new HashMap<>();
    private final Map<Integer, Venue> venuesById = new HashMap<>();

    public void addEvent(Event event) { eventsById.put(event.getEventId(), event); }
    public void addWaiter(Waiter waiter) { waitersById.put(waiter.getWaiterId(), waiter); }
    public void addVenue(Venue venue) { venuesById.put(venue.getVenueId(), venue); }

    public Event getEvent(int eventId) { return eventsById.get(eventId); }
    public Waiter getWaiter(int waiterId) { return waitersById.get(waiterId); }
    public Venue getVenue(int venueId) { return venuesById.get(venueId); }

    public Collection<Event> getAllEvents() { return eventsById.values(); }
    public Collection<Waiter> getAllWaiters() { return waitersById.values(); }
    public Collection<Venue> getAllVenues() { return venuesById.values(); }


    public List<Event> getEventsByDay(int day) {
        List<Event> res = new ArrayList<>();
        for (Event event : eventsById.values()) if (event.getDay() == day) res.add(event);
        return res;
    }

    public void clearAll() {
        eventsById.clear();
        waitersById.clear();
        venuesById.clear();
    }
}
