package Business;

import java.util.Arrays;

public class Waiter {
    private final int waiterId;
    private final int experience;
    private  boolean[] availabilityByDay;
    private final String FirstName;

    public Waiter(int waiterId, int experience, boolean[] availabilityByDay, String FirstName) {
        this.waiterId = waiterId;
        this.experience = experience;
        this.availabilityByDay = availabilityByDay;
        this.FirstName = FirstName;
    }

    public int getWaiterId() { return waiterId; }
    public int getExperience() { return experience; }

    public boolean isAvailable(int day) {
        if (availabilityByDay == null) return false;
        if (day < 0 || day >= availabilityByDay.length) return false;
        return availabilityByDay[day];
    }
    public void setAvailabilityByDay(boolean[] availabilityByDay) {
        this.availabilityByDay = availabilityByDay;
    }

    public boolean[] getAvailabilityByDay() {
        return availabilityByDay;
    }


}
