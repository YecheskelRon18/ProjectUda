package Data;

import Business.BusinessContext;
import Business.Venue;
import Business.Event;
import Business.Waiter;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

public class DataLoader {

    public static BusinessContext load() {
        BusinessContext context = new BusinessContext();
        try (Connection connection = DatabaseManager.getConnection()) {
            loadVenues(connection, context);
            loadEvents(connection, context);
            int maxDay = getMaxDay(connection);
            Map<Integer, Waiter> waiters = loadWaiters(connection);
            loadAvailability(connection, waiters, maxDay);
            for (Waiter waiter : waiters.values()) {
                context.addWaiter(waiter);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return context;
    }

    private static void loadVenues(Connection connection, BusinessContext context) throws Exception {
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT venueId,name,capacity FROM Venues")) {
            while (resultSet.next()) {
                context.addVenue(new Venue(
                        resultSet.getInt("venueId"),
                        resultSet.getString("name"),
                        resultSet.getInt("capacity")
                ));
            }
        }
    }

    private static void loadEvents(Connection connection, BusinessContext context) throws Exception {
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT eventId,day,venueId,guestCount,workersNeeded FROM Events")) {
            while (resultSet.next()) {
                context.addEvent(new Event(
                        resultSet.getInt("eventId"),
                        resultSet.getInt("day"),
                        resultSet.getInt("guestCount"),
                        context.getVenueById(resultSet.getInt("venueId")),
                        resultSet.getInt("workersNeeded"),
                        0 // Default min experience
                ));
            }
        }
    }

    private static Map<Integer, Waiter> loadWaiters(Connection connection) throws Exception {
        Map<Integer, Waiter> waiters = new HashMap<>();
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT waiterId,experience,firstName,lastName FROM Waiters")) {
            while (resultSet.next()) {
                int id = resultSet.getInt("waiterId");
                int exp = resultSet.getInt("experience");
                String name = resultSet.getString("firstName") + " " + resultSet.getString("lastName");
                waiters.put(id, new Waiter(id, name, exp, null, 20));
            }
        }
        return waiters;
    }

    private static int getMaxDay(Connection connection) throws Exception {
        int maxDay = 31;
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT ISNULL(MAX(dayToken),31) FROM WaiterAvailability")) {
            if (resultSet.next()) maxDay = resultSet.getInt(1);
        }
        return maxDay;
    }

    private static void loadAvailability(Connection connection, Map<Integer, Waiter> waiters, int maxDay) throws Exception {
        Map<Integer, boolean[]> avail = new HashMap<>();
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT waiterId,dayToken,isAvailable FROM WaiterAvailability")) {
            while (resultSet.next()) {
                int waiterId = resultSet.getInt("waiterId");
                int dayToken = resultSet.getInt("dayToken");
                boolean isAvail = resultSet.getBoolean("isAvailable");
                boolean[] array = avail.computeIfAbsent(waiterId, k -> new boolean[maxDay + 1]);
                array[dayToken] = isAvail;
            }
        }
        for (int id : waiters.keySet()) {
            waiters.get(id).setAvailability(avail.getOrDefault(id, new boolean[maxDay + 1]));
        }
    }
}
