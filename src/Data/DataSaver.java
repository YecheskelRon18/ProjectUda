package Data;

import Business.Event;
import Business.MonthSchedule;
import Business.Waiter;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.Map;

public class DataSaver {

    public static void saveSchedule(Connection connection, MonthSchedule schedule, int runId) throws Exception {
        String sql = "INSERT INTO Assignments (runId, eventId, waiterId) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            for (Map.Entry<Event, List<Waiter>> entry : schedule.getAssignments().entrySet()) {
                Event event = entry.getKey();
                for (Waiter waiter : entry.getValue()) {
                    ps.setInt(1, runId);
                    ps.setInt(2, event.getId());
                    ps.setInt(3, waiter.getId());
                    ps.addBatch();
                }
            }
            ps.executeBatch();
            System.out.println("Schedule saved to database successfully with runId: " + runId);
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }
}
