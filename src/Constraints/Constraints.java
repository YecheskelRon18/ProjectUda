package Constraints;

import Business.BusinessContext;
import Business.Event;
import Business.MonthSchedule;
import Business.Waiter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Constraints {

    // Constants for weights
    private static final int AVAILABILITY_WEIGHT = 1000;
    private static final int EXPERIENCE_WEIGHT = 500;
    private static final int FAIRNESS_WEIGHT = 100;
    private static final int MIN_WAITERS_WEIGHT = 800;
    private static final int NO_DOUBLE_SHIFT_WEIGHT = 1000;

    public int calculateTotalPenalty(MonthSchedule schedule, BusinessContext context) {
        int total = 0;
        total += availabilityPenalty(schedule, context);
        total += experiencePenalty(schedule, context);
        total += fairnessPenalty(schedule, context);
        total += minWaitersPenalty(schedule, context);
        total += noDoubleShiftPenalty(schedule, context);
        return total;
    }

    private int availabilityPenalty(MonthSchedule schedule, BusinessContext context) {
        int penalty = 0;
        for (Map.Entry<Event, List<Waiter>> entry : schedule.getAssignments().entrySet()) {
            Event event = entry.getKey();
            for (Waiter waiter : entry.getValue()) {
                if (!waiter.isAvailable(event.getDay())) {
                    penalty += AVAILABILITY_WEIGHT;
                }
            }
        }
        return penalty;
    }

    private int experiencePenalty(MonthSchedule schedule, BusinessContext context) {
        int penalty = 0;
        for (Map.Entry<Event, List<Waiter>> entry : schedule.getAssignments().entrySet()) {
            Event event = entry.getKey();
            for (Waiter waiter : entry.getValue()) {
                if (waiter.getExperienceLevel() < event.getMinExperienceLevel()) {
                    penalty += EXPERIENCE_WEIGHT;
                }
            }
        }
        return penalty;
    }

    private int fairnessPenalty(MonthSchedule schedule, BusinessContext context) {
        Map<Waiter, Integer> counts = new HashMap<>();
        for (Waiter w : context.getWaiters()) {
            counts.put(w, 0);
        }
        for (List<Waiter> waiters : schedule.getAssignments().values()) {
            for (Waiter w : waiters) {
                counts.put(w, counts.getOrDefault(w, 0) + 1);
            }
        }

        if (counts.isEmpty()) return 0;

        int totalAssignments = 0;
        for (int count : counts.values()) {
            totalAssignments += count;
        }
        double avg = (double) totalAssignments / counts.size();

        int penalty = 0;
        for (int count : counts.values()) {
            int diff = (int) Math.abs(count - avg);
            if (diff > 2) {
                penalty += (diff * FAIRNESS_WEIGHT);
            }
        }
        return penalty;
    }

    private int minWaitersPenalty(MonthSchedule schedule, BusinessContext context) {
        int penalty = 0;
        for (Event event : context.getEvents()) {
            int count = schedule.getAssignedCount(event);
            if (count != event.getRequiredWaiters()) {
                int diff = Math.abs(event.getRequiredWaiters() - count);
                penalty += (diff * MIN_WAITERS_WEIGHT);
            }
        }
        return penalty;
    }

    private int noDoubleShiftPenalty(MonthSchedule schedule, BusinessContext context) {
        int penalty = 0;
        for (Waiter waiter : context.getWaiters()) {
            List<Event> assignedEvents = schedule.getEventsForWaiter(waiter);
            if (hasDoubleBooking(assignedEvents)) {
                penalty += NO_DOUBLE_SHIFT_WEIGHT;
            }
        }
        return penalty;
    }

    private boolean hasDoubleBooking(List<Event> assignedEvents) {
        for (int i = 0; i < assignedEvents.size(); i++) {
            for (int j = i + 1; j < assignedEvents.size(); j++) {
                if (assignedEvents.get(i).conflictsWith(assignedEvents.get(j))) {
                    return true;
                }
            }
        }
        return false;
    }
}
