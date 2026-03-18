import Business.*;
import java.sql.*;
import java.util.*;

public class LoadData {

    public static BusinessContext load() {

        BusinessContext ctx = new BusinessContext();

        try (Connection con = DataBaseBusiness.getConnection()) {

            int maxDay = 31;
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT ISNULL(MAX(dayToken),31) FROM WaiterAvailability")) {
                if (rs.next()) maxDay = rs.getInt(1);
            }

            Map<Integer, Waiter> waiters = new HashMap<>();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT waiterId,experience,firstName,lastName FROM Waiters");
            while (rs.next()) {
                int id = rs.getInt("waiterId");
                int exp = rs.getInt("experience");
                String firstName = rs.getString("firstName");
                String lastName = rs.getString("lastName");
                Waiter w = new Waiter(id,exp,);
                waiters.put(id,w);
                ctx.addWaiter(w);
            }

            rs = st.executeQuery("SELECT venueId,name,capacity FROM Venues");
            while (rs.next()) {
                ctx.addVenue(new Venue(
                        rs.getInt("venueId"),
                        rs.getString("name"),
                        rs.getInt("capacity")
                ));
            }

            rs = st.executeQuery("SELECT eventId,day,venueId,guestCount,workersNeeded FROM Events");
            while (rs.next()) {
                ctx.addEvent(new Event(
                        rs.getInt("eventId"),
                        rs.getInt("day"),
                        rs.getInt("venueId"),
                        rs.getInt("guestCount"),
                        rs.getInt("workersNeeded")
                ));
            }

            Map<Integer, boolean[]> avail = new HashMap<>();

            rs = st.executeQuery("SELECT waiterId,dayToken,isAvailable FROM WaiterAvailability");
            while (rs.next()) {
                int wid = rs.getInt("waiterId");
                int d = rs.getInt("dayToken");
                boolean a = rs.getBoolean("isAvailable");
                boolean[] arr = avail.computeIfAbsent(wid,k->new boolean[maxDay+1]);
                arr[d] = a;
            }

            for (int id : waiters.keySet()) {
                waiters.get(id).setAvailabilityByDay(avail.getOrDefault(id,new boolean[maxDay+1]));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return ctx;
    }
}
