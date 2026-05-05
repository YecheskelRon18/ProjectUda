package WebApplication;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import Data.DatabaseManager;

public class UploadHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (!exchange.getRequestMethod().equalsIgnoreCase("POST")) {
            exchange.sendResponseHeaders(405, -1);
            return;
        }

        String body = WebUtils.readBody(exchange);
        String waitersCsv = WebUtils.getValue(body, "waiters");
        String venuesCsv = WebUtils.getValue(body, "venues");
        String eventsCsv = WebUtils.getValue(body, "events");

        try (Connection conn = DatabaseManager.getConnection()) {
            conn.setAutoCommit(false);
            
            if (!waitersCsv.isEmpty()) processCsv(conn, waitersCsv, "INSERT INTO Waiters (name) VALUES (?)");
            if (!venuesCsv.isEmpty()) processCsv(conn, venuesCsv, "INSERT INTO Venues (name, location) VALUES (?, 'Default')");
            if (!eventsCsv.isEmpty()) processCsv(conn, eventsCsv, "INSERT INTO Events (name, eventDate) VALUES (?, '2026-05-01')");

            conn.commit();
            WebUtils.sendJson(exchange, "{\"status\":\"success\"}", 200);
        } catch (Exception e) {
            e.printStackTrace();
            WebUtils.sendJson(exchange, "{\"status\":\"fail\", \"message\":\"" + WebUtils.escapeJson(e.getMessage()) + "\"}", 400);
        }
    }

    private void processCsv(Connection conn, String csvContent, String sql) throws Exception {
        String[] lines = csvContent.split("\n");
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                ps.setString(1, parts[0].trim());
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }
}
