package Business;

public class MonthSchedule {
    //month schedule for a month
    protected Event[] EventOnDay = new Event[31];
    private int DayToken;
    private int VenueId;

    //gets a daytoken and returns the event on the specific day
    public Event getEventOnSpecificDay(int DayToken) {
        return EventOnDay[DayToken];
    }
}
