package WebApplication;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;

public class ResultsHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        try (java.sql.Connection conn = Data.DatabaseManager.getConnection();
             java.sql.Statement st = conn.createStatement();
             java.sql.ResultSet rs = st.executeQuery("SELECT TOP 10 * FROM AlgorithmRuns ORDER BY runDate DESC")) {
            
            StringBuilder sb = new StringBuilder("[");
            while (rs.next()) {
                if (sb.length() > 1) sb.append(",");
                sb.append(String.format("{\"id\":%d, \"fitness\":%.4f, \"penalty\":%d, \"date\":\"%s\"}", 
                    rs.getInt("runId"), rs.getDouble("bestFitness"), rs.getInt("totalPenalty"), rs.getString("runDate")));
            }
            sb.append("]");
            WebUtils.sendJson(exchange, sb.toString(), 200);
        } catch (Exception e) { 
            e.printStackTrace(); 
            exchange.sendResponseHeaders(500, -1); 
        }
    }
}
