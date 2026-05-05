package Data;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseManager {

    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=DataBaseBusiness;encrypt=true;trustServerCertificate=true";

    private static final String USER = "ProjectUser";
    private static final String PASSWORD = "ProjectPass123";

    public static Connection getConnection() throws Exception {
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}