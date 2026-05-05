package WebApplication;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;

public class RunHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (!exchange.getRequestMethod().equalsIgnoreCase("POST")) {
            exchange.sendResponseHeaders(405, -1);
            return;
        }

        String body = WebUtils.readBody(exchange);
        int uid = Integer.parseInt(WebUtils.getValue(body, "userId"));
        int pop = Integer.parseInt(WebUtils.getValue(body, "popSize"));
        int gen = Integer.parseInt(WebUtils.getValue(body, "generations"));
        double cross = Double.parseDouble(WebUtils.getValue(body, "crossover"));
        double mut = Double.parseDouble(WebUtils.getValue(body, "mutation"));
        int tour = Integer.parseInt(WebUtils.getValue(body, "tournament"));

        try (java.sql.Connection conn = Data.DatabaseManager.getConnection()) {
            String sqlRun = "INSERT INTO AlgorithmRuns (userId, populationSize, maxGenerations, crossoverRate, mutationRate, tournamentSize) OUTPUT INSERTED.runId VALUES (?, ?, ?, ?, ?, ?)";
            java.sql.PreparedStatement ps = conn.prepareStatement(sqlRun);
            ps.setInt(1, uid); ps.setInt(2, pop); ps.setInt(3, gen); ps.setDouble(4, cross); ps.setDouble(5, mut); ps.setInt(6, tour);
            java.sql.ResultSet rs = ps.executeQuery(); rs.next();
            int runId = rs.getInt(1);

            Business.BusinessContext ctx = Data.DataLoader.load();
            Constraints.Constraints constraints = new Constraints.Constraints();
            GeneticAlgorithm.Fitness fit = new GeneticAlgorithm.Fitness(constraints);
            GeneticAlgorithm.GeneticEngine engine = new GeneticAlgorithm.GeneticEngine(ctx, fit, pop, gen, cross, mut, tour);
            GeneticAlgorithm.Individual best = engine.run();

            Data.DataSaver.saveSchedule(conn, best.getSchedule(), runId);
            
            java.sql.PreparedStatement up = conn.prepareStatement("UPDATE AlgorithmRuns SET bestFitness=?, totalPenalty=? WHERE runId=?");
            up.setDouble(1, best.getFitness());
            up.setInt(2, constraints.calculateTotalPenalty(best.getSchedule(), ctx));
            up.setInt(3, runId); up.executeUpdate();

            WebUtils.sendJson(exchange, "{\"status\":\"success\", \"runId\":" + runId + "}", 200);
        } catch (Exception e) { 
            e.printStackTrace(); 
            exchange.sendResponseHeaders(500, -1); 
        }
    }
}
