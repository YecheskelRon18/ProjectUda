import java.sql.Connection;
import java.sql.DriverManager;

public class DataBaseBusiness {

    public static Connection getConnection() throws Exception {

        String url =
                "jdbc:sqlserver://(localdb)\\MSSQLLocalDB;" +
                        "databaseName=DataBasaBusiness;" +
                        "integratedSecurity=true;" +
                        "encrypt=true;" +
                        "trustServerCertificate=true";

        return DriverManager.getConnection(url);
    }

    public static void main(String[] args) {
        try (Connection c = getConnection()) {
            System.out.println("CONNECTED TO DATABASE!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

