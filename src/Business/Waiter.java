package Business;

import java.util.Objects;

public class Waiter {
    private int id;
    private String name;
    private int experienceLevel;
    private boolean[] availability; // index = day (0-30), one slot per day
    private int maxShiftsPerMonth;

    public Waiter(int id, String name, int experienceLevel, boolean[] availability, int maxShiftsPerMonth) {
        this.id = id;
        this.name = name;
        this.experienceLevel = experienceLevel;
        this.availability = availability;
        this.maxShiftsPerMonth = maxShiftsPerMonth;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getExperienceLevel() { return experienceLevel; }
    public boolean[] getAvailability() { return availability; }
    public int getMaxShiftsPerMonth() { return maxShiftsPerMonth; }

    public void setAvailability(boolean[] availability) { this.availability = availability; }

    public boolean isAvailable(int day) {
        if (availability == null) return false;
        if (day < 0 || day >= availability.length) return false;
        return availability[day];
    }

    @Override
    public String toString() {
        return "Waiter{" + "id=" + id + ", name='" + name + '\'' + ", experienceLevel=" + experienceLevel + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Waiter waiter = (Waiter) o;
        return id == waiter.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
