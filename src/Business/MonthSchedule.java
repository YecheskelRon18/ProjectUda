package Business;

import java.util.*;

public class MonthSchedule {
    private Map<Event, List<Waiter>> assignments;

    public MonthSchedule() {
        this.assignments = new HashMap<>();
    }

    public MonthSchedule(Map<Event, List<Waiter>> assignments) {
        this.assignments = new HashMap<>(assignments);
    }

    public MonthSchedule(MonthSchedule other) {
        this.assignments = new HashMap<>();
        for (Map.Entry<Event, List<Waiter>> entry : other.assignments.entrySet()) {
            this.assignments.put(entry.getKey(), new ArrayList<>(entry.getValue()));
        }
    }

    public void assignWaiterToEvent(Event event, Waiter waiter) {
        assignments.computeIfAbsent(event, k -> new ArrayList<>()).add(waiter);
    }

    public void removeWaiterFromEvent(Event event, Waiter waiter) {
        List<Waiter> waiters = assignments.get(event);
        if (waiters != null) {
            waiters.remove(waiter);
            if (waiters.isEmpty()) {
                assignments.remove(event);
            }
        }
    }

    public List<Waiter> getAssignedWaiters(Event event) {
        return assignments.getOrDefault(event, new ArrayList<>());
    }

    public Map<Event, List<Waiter>> getAssignments() {
        return assignments;
    }

    public int getAssignedCount(Event event) {
        return getAssignedWaiters(event).size();
    }

    public boolean isWaiterAssignedToEvent(Event event, Waiter waiter) {
        List<Waiter> waiters = assignments.get(event);
        return waiters != null && waiters.contains(waiter);
    }

    public MonthSchedule deepCopy() {
        return new MonthSchedule(this);
    }

    public int countTotalAssignments() {
        int count = 0;
        for (List<Waiter> waiters : assignments.values()) {
            count += waiters.size();
        }
        return count;
    }

    public int countAssignmentsForWaiter(Waiter waiter) {
        int count = 0;
        for (List<Waiter> waiters : assignments.values()) {
            if (waiters.contains(waiter)) {
                count++;
            }
        }
        return count;
    }

    public List<Event> getEventsForWaiter(Waiter waiter) {
        List<Event> events = new ArrayList<>();
        for (Map.Entry<Event, List<Waiter>> entry : assignments.entrySet()) {
            if (entry.getValue().contains(waiter)) {
                events.add(entry.getKey());
            }
        }
        return events;
    }

    public boolean hasConflict(Waiter waiter, Event event) {
        List<Event> assignedEvents = getEventsForWaiter(waiter);
        for (Event assigned : assignedEvents) {
            if (assigned.conflictsWith(event)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "MonthSchedule{" + "assignments=" + assignments + '}';
    }
}
