package Business;

import java.util.Objects;

public class Venue {
    private int id;
    private String name;
    private int capacity;

    public Venue(int id, String name, int capacity) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getCapacity() { return capacity; }

    @Override
    public String toString() {
        return "Venue{" + "id=" + id + ", name='" + name + '\'' + ", capacity=" + capacity + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Venue venue = (Venue) o;
        return id == venue.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
