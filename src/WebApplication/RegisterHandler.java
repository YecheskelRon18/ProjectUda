package WebApplication;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.sql.Statement;

public class RegisterHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (!exchange.getRequestMethod().equalsIgnoreCase("POST")) {
            exchange.sendResponseHeaders(405, -1);
            return;
        }
        
        String body = WebUtils.readBody(exchange);
        String user = WebUtils.getValue(body, "username");
        String pass = WebUtils.getValue(body, "password");

        try (java.sql.Connection conn = Data.DatabaseManager.getConnection();
             java.sql.PreparedStatement ps = conn.prepareStatement(
                 "INSERT INTO Users (username, passwordHash, role) VALUES (?, ?, 'USER')", 
                 Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, user);
            ps.setString(2, pass);
            ps.executeUpdate();
            
            java.sql.ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int newId = rs.getInt(1);
                String resp = "{\"status\":\"success\", \"role\":\"USER\", \"userId\":" + newId + "}";
                WebUtils.sendJson(exchange, resp, 200);
            } else {
                WebUtils.sendJson(exchange, "{\"status\":\"fail\", \"message\":\"Failed to retrieve ID\"}", 400);
            }
        } catch (Exception e) { 
            e.printStackTrace(); 
            String msg = WebUtils.escapeJson(e.getMessage());
            WebUtils.sendJson(exchange, "{\"status\":\"fail\", \"message\":\"" + msg + "\"}", 400); 
        }
    }
}
