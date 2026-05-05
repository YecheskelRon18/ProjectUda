package WebApplication;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;

public class LoginHandler implements HttpHandler {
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
             java.sql.PreparedStatement ps = conn.prepareStatement("SELECT userId, role FROM Users WHERE username=? AND passwordHash=?")) {
            ps.setString(1, user);
            ps.setString(2, pass);
            java.sql.ResultSet rs = ps.executeQuery();
            
            String resp;
            if (rs.next()) {
                resp = "{\"status\":\"success\", \"role\":\"" + rs.getString("role") + "\", \"userId\":" + rs.getInt("userId") + "}";
            } else {
                resp = "{\"status\":\"fail\"}";
            }
            WebUtils.sendJson(exchange, resp, 200);
        } catch (Exception e) { 
            e.printStackTrace(); 
            exchange.sendResponseHeaders(500, -1); 
        }
    }
}
